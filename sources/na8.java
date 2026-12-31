// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class na8 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xb8 b;

    public /* synthetic */ na8(xb8 xb8Var, byte b) {
        this.a = b;
        this.b = xb8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        xb8 xb8Var = this.b;
        switch (b) {
            case 0:
                if (!xb8Var.p0(true)) {
                    wx5 I = wx5.I(xb8Var.n0.w, xb8Var.f0, view);
                    I.b(R.drawable.msg_edit, rf6.M0(2131748446, null), new ka8(xb8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, rf6.M0(2131748445, null), new ka8(xb8Var, (byte) 7), xb8Var.o3 > 0);
                    I.Y(5);
                    I.l0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                xb8Var.p0.j(xb8Var.p0(false));
                break;
        }
        return true;
    }
}
