// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h98 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ya8 b;

    public /* synthetic */ h98(ya8 ya8Var, byte b) {
        this.a = b;
        this.b = ya8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        ya8 ya8Var = this.b;
        switch (b) {
            case 0:
                if (!ya8Var.v0(true)) {
                    hx5 I = hx5.I(ya8Var.z0.w, ya8Var.r0, view);
                    I.b(R.drawable.msg_edit, ue6.M0(2131748553, null), new e98(ya8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, ue6.M0(2131748552, null), new e98(ya8Var, (byte) 7), ya8Var.A3 > 0);
                    I.Y(5);
                    I.f0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                ya8Var.B0.j(ya8Var.v0(false));
                break;
        }
        return true;
    }
}
