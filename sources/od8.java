// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class od8 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef8 b;

    public /* synthetic */ od8(ef8 ef8Var, byte b) {
        this.a = b;
        this.b = ef8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        ef8 ef8Var = this.b;
        switch (b) {
            case 0:
                if (!ef8Var.p0(true)) {
                    s06 I = s06.I(ef8Var.k0.w, ef8Var.c0, view);
                    I.b(R.drawable.msg_edit, hi6.M0(2131748528, null), new ld8(ef8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, hi6.M0(2131748527, null), new ld8(ef8Var, (byte) 7), ef8Var.l3 > 0);
                    I.Y(5);
                    I.l0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                ef8Var.m0.j(ef8Var.p0(false));
                break;
        }
        return true;
    }
}
