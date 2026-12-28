// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                lpb lpbVar = e0Var.R1;
                if (lpbVar instanceof npb) {
                    int i = e0Var.b2 + 1;
                    e0Var.b2 = i;
                    mpb[] mpbVarArr = e0Var.c2;
                    byte b2 = 0;
                    if (i >= mpbVarArr.length) {
                        e0Var.b2 = 0;
                        i = 0;
                    }
                    if (mpbVarArr[i] == null) {
                        eod eodVar = new eod();
                        eodVar.tone = ozh.b(lpbVar);
                        eodVar.num = i;
                        ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(eodVar, new lc(b2), new c0(e0Var, i, b2));
                    }
                    e0Var.a2.O(true);
                    break;
                }
                break;
        }
    }
}
