// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pl8 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn8 b;

    public /* synthetic */ pl8(fn8 fn8Var, byte b) {
        this.a = b;
        this.b = fn8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        fn8 fn8Var = this.b;
        switch (b) {
            case 0:
                if (!fn8Var.p0(true)) {
                    y66 I = y66.I(fn8Var.n0.w, fn8Var.f0, view);
                    I.b(R.drawable.msg_edit, qo6.M0(2131748449, null), new ml8(fn8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, qo6.M0(2131748448, null), new ml8(fn8Var, (byte) 7), fn8Var.o3 > 0);
                    I.Y(5);
                    I.l0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                fn8Var.p0.j(fn8Var.p0(false));
                break;
        }
        return true;
    }
}
