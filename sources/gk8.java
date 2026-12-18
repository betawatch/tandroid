// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gk8 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl8 b;

    public /* synthetic */ gk8(xl8 xl8Var, byte b) {
        this.a = b;
        this.b = xl8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        xl8 xl8Var = this.b;
        switch (b) {
            case 0:
                if (!xl8Var.p0(true)) {
                    y56 I = y56.I(xl8Var.n0.w, xl8Var.f0, view);
                    I.b(R.drawable.msg_edit, on6.M0(2131748492, null), new dk8(xl8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, on6.M0(2131748491, null), new dk8(xl8Var, (byte) 7), xl8Var.o3 > 0);
                    I.Y(5);
                    I.l0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                xl8Var.p0.j(xl8Var.p0(false));
                break;
        }
        return true;
    }
}
