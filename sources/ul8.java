// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ul8 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jn8 b;

    public /* synthetic */ ul8(jn8 jn8Var, byte b) {
        this.a = b;
        this.b = jn8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        jn8 jn8Var = this.b;
        switch (b) {
            case 0:
                if (!jn8Var.p0(true)) {
                    g76 I = g76.I(jn8Var.n0.w, jn8Var.f0, view);
                    I.b(R.drawable.msg_edit, xo6.M0(2131748446, null), new rl8(jn8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, xo6.M0(2131748445, null), new rl8(jn8Var, (byte) 7), jn8Var.o3 > 0);
                    I.Y(5);
                    I.l0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                jn8Var.p0.j(jn8Var.p0(false));
                break;
        }
        return true;
    }
}
