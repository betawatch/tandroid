// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                    c0c[] c0cVarArr = e0Var.c2;
                    byte b2 = 0;
                    if (i >= c0cVarArr.length) {
                        e0Var.b2 = 0;
                        i = 0;
                    }
                    if (c0cVarArr[i] == null) {
                        suc sucVar = new suc();
                        sucVar.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                        sucVar.num = i;
                        ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(sucVar, new oc(b2), new c0(e0Var, i, b2));
                    }
                    e0Var.a2.O(true);
                    break;
                }
                break;
        }
    }
}
