// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                afb afbVar = e0Var.R1;
                if (afbVar instanceof cfb) {
                    int i = e0Var.b2 + 1;
                    e0Var.b2 = i;
                    bfb[] bfbVarArr = e0Var.c2;
                    byte b2 = 0;
                    if (i >= bfbVarArr.length) {
                        e0Var.b2 = 0;
                        i = 0;
                    }
                    if (bfbVarArr[i] == null) {
                        g0e g0eVar = new g0e();
                        g0eVar.tone = hci.b(afbVar);
                        g0eVar.num = i;
                        ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(g0eVar, new mc(b2), new c0(e0Var, i, b2));
                    }
                    e0Var.a2.O(true);
                    break;
                }
                break;
        }
    }
}
