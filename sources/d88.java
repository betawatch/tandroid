// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d88 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t98 b;

    public /* synthetic */ d88(t98 t98Var, byte b) {
        this.a = b;
        this.b = t98Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        t98 t98Var = this.b;
        switch (b) {
            case 0:
                if (!t98Var.v0(true)) {
                    jw5 I = jw5.I(t98Var.z0.w, t98Var.r0, view);
                    I.b(R.drawable.msg_edit, xd6.M0(2131748556, null), new a88(t98Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, xd6.M0(2131748555, null), new a88(t98Var, (byte) 7), t98Var.A3 > 0);
                    I.Y(5);
                    I.f0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                t98Var.B0.j(t98Var.v0(false));
                break;
        }
        return true;
    }
}
