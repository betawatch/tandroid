// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tlgen.TLMethod_aicompose_getToneExample;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class a0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e0 b;

    public /* synthetic */ a0(e0 e0Var, byte b) {
        this.a = b;
        this.b = e0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        e0 e0Var = this.b;
        switch (b) {
            case 0:
                e0Var.dismiss();
                break;
            default:
                TL_aicompose.AiComposeTone aiComposeTone = e0Var.R1;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    int i = e0Var.b2 + 1;
                    e0Var.b2 = i;
                    TL_aicompose.aiComposeToneExample[] aicomposetoneexampleArr = e0Var.c2;
                    byte b2 = 0;
                    if (i >= aicomposetoneexampleArr.length) {
                        e0Var.b2 = 0;
                        i = 0;
                    }
                    if (aicomposetoneexampleArr[i] == null) {
                        TLMethod_aicompose_getToneExample tLMethod_aicompose_getToneExample = new TLMethod_aicompose_getToneExample();
                        tLMethod_aicompose_getToneExample.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                        tLMethod_aicompose_getToneExample.num = i;
                        ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(tLMethod_aicompose_getToneExample, new oc((byte) 0), new c0(e0Var, i, b2));
                    }
                    e0Var.a2.O(true);
                    break;
                }
                break;
        }
    }
}
