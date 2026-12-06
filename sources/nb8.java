// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class nb8 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd8 b;

    public /* synthetic */ nb8(dd8 dd8Var, byte b) {
        this.a = b;
        this.b = dd8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        dd8 dd8Var = this.b;
        switch (b) {
            case 0:
                if (!dd8Var.p0(true)) {
                    sy5 I = sy5.I(dd8Var.j0.w, dd8Var.b0, view);
                    I.b(R.drawable.msg_edit, fg6.M0(2131748554, null), new kb8(dd8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, fg6.M0(2131748553, null), new kb8(dd8Var, (byte) 7), dd8Var.k3 > 0);
                    I.Y(5);
                    I.l0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                dd8Var.l0.j(dd8Var.p0(false));
                break;
        }
        return true;
    }
}
