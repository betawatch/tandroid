// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                srb srbVar = e0Var.R1;
                if (srbVar instanceof urb) {
                    int i = e0Var.b2 + 1;
                    e0Var.b2 = i;
                    trb[] trbVarArr = e0Var.c2;
                    byte b2 = 0;
                    if (i >= trbVarArr.length) {
                        e0Var.b2 = 0;
                        i = 0;
                    }
                    if (trbVarArr[i] == null) {
                        zqd zqdVar = new zqd();
                        zqdVar.tone = e3i.b(srbVar);
                        zqdVar.num = i;
                        ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(zqdVar, new lc(b2), new c0(e0Var, i, b2));
                    }
                    e0Var.a2.O(true);
                    break;
                }
                break;
        }
    }
}
