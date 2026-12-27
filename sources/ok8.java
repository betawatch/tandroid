// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ok8 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm8 b;

    public /* synthetic */ ok8(fm8 fm8Var, byte b) {
        this.a = b;
        this.b = fm8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        fm8 fm8Var = this.b;
        switch (b) {
            case 0:
                if (!fm8Var.p0(true)) {
                    w66 I = w66.I(fm8Var.n0.w, fm8Var.f0, view);
                    I.b(R.drawable.msg_edit, oo6.M0(2131748449, null), new lk8(fm8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, oo6.M0(2131748448, null), new lk8(fm8Var, (byte) 7), fm8Var.o3 > 0);
                    I.Y(5);
                    I.l0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                fm8Var.p0.j(fm8Var.p0(false));
                break;
        }
        return true;
    }
}
