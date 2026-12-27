// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                    j1c[] j1cVarArr = e0Var.c2;
                    byte b2 = 0;
                    if (i >= j1cVarArr.length) {
                        e0Var.b2 = 0;
                        i = 0;
                    }
                    if (j1cVarArr[i] == null) {
                        awc awcVar = new awc();
                        awcVar.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                        awcVar.num = i;
                        ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(awcVar, new oc(b2), new c0(e0Var, i, b2));
                    }
                    e0Var.a2.O(true);
                    break;
                }
                break;
        }
    }
}
