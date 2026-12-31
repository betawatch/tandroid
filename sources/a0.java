// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
                ikb ikbVar = e0Var.R1;
                if (ikbVar instanceof kkb) {
                    int i = e0Var.b2 + 1;
                    e0Var.b2 = i;
                    jkb[] jkbVarArr = e0Var.c2;
                    byte b2 = 0;
                    if (i >= jkbVarArr.length) {
                        e0Var.b2 = 0;
                        i = 0;
                    }
                    if (jkbVarArr[i] == null) {
                        b0e b0eVar = new b0e();
                        b0eVar.tone = kbi.b(ikbVar);
                        b0eVar.num = i;
                        ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(b0eVar, new mc(b2), new c0(e0Var, i, b2));
                    }
                    e0Var.a2.O(true);
                    break;
                }
                break;
        }
    }
}
