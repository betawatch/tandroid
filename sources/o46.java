// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o46 implements m8, mmc {
    public final /* synthetic */ h56 a;

    public /* synthetic */ o46(h56 h56Var) {
        this.a = h56Var;
    }

    @Override // mmc
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        x46 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        h56 h56Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (h56Var = this.a).s1) != null && o8Var.isShowing()) {
            h56Var.s1.d(true);
        }
    }
}
