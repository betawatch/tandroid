// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ff8 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg8 b;

    public /* synthetic */ ff8(vg8 vg8Var, byte b) {
        this.a = b;
        this.b = vg8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        vg8 vg8Var = this.b;
        switch (b) {
            case 0:
                if (!vg8Var.p0(true)) {
                    g16 I = g16.I(vg8Var.k0.w, vg8Var.c0, view);
                    I.b(R.drawable.msg_edit, wi6.M0(2131748479, null), new cf8(vg8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, wi6.M0(2131748478, null), new cf8(vg8Var, (byte) 7), vg8Var.l3 > 0);
                    I.Y(5);
                    I.l0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                vg8Var.m0.j(vg8Var.p0(false));
                break;
        }
        return true;
    }
}
