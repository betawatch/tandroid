// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r46 implements m8, vmc {
    public final /* synthetic */ k56 a;

    public /* synthetic */ r46(k56 k56Var) {
        this.a = k56Var;
    }

    @Override // vmc
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        a56 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        k56 k56Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (k56Var = this.a).s1) != null && o8Var.isShowing()) {
            k56Var.s1.d(true);
        }
    }
}
