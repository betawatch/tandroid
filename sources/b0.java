// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tlgen.TLMethod_aicompose_getToneExample;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f0 b;

    public /* synthetic */ b0(f0 f0Var, byte b) {
        this.a = b;
        this.b = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        f0 f0Var = this.b;
        switch (b) {
            case 0:
                f0Var.dismiss();
                break;
            default:
                TL_aicompose.AiComposeTone aiComposeTone = f0Var.O1;
                if (aiComposeTone instanceof TL_aicompose.TL_aiComposeTone) {
                    int i = f0Var.Y1 + 1;
                    f0Var.Y1 = i;
                    TL_aicompose.aiComposeToneExample[] aicomposetoneexampleArr = f0Var.Z1;
                    byte b2 = 0;
                    if (i >= aicomposetoneexampleArr.length) {
                        f0Var.Y1 = 0;
                        i = 0;
                    }
                    if (aicomposetoneexampleArr[i] == null) {
                        TLMethod_aicompose_getToneExample tLMethod_aicompose_getToneExample = new TLMethod_aicompose_getToneExample();
                        tLMethod_aicompose_getToneExample.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                        tLMethod_aicompose_getToneExample.num = i;
                        ConnectionsManager.getInstance(f0Var.a).sendRequestTyped(tLMethod_aicompose_getToneExample, new tc((byte) 0), new d0(f0Var, i, b2));
                    }
                    f0Var.X1.O(true);
                    break;
                }
                break;
        }
    }
}
