// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g98 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xa8 b;

    public /* synthetic */ g98(xa8 xa8Var, byte b) {
        this.a = b;
        this.b = xa8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        xa8 xa8Var = this.b;
        switch (b) {
            case 0:
                if (!xa8Var.v0(true)) {
                    ix5 I = ix5.I(xa8Var.z0.w, xa8Var.r0, view);
                    I.b(R.drawable.msg_edit, ve6.M0(2131748556, null), new d98(xa8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, ve6.M0(2131748555, null), new d98(xa8Var, (byte) 7), xa8Var.A3 > 0);
                    I.Y(5);
                    I.f0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                xa8Var.B0.j(xa8Var.v0(false));
                break;
        }
        return true;
    }
}
