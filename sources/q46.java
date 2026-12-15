// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q46 implements m8, tmc {
    public final /* synthetic */ j56 a;

    public /* synthetic */ q46(j56 j56Var) {
        this.a = j56Var;
    }

    @Override // tmc
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        z46 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        j56 j56Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (j56Var = this.a).s1) != null && o8Var.isShowing()) {
            j56Var.s1.d(true);
        }
    }
}
