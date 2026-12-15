// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pd8 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ff8 b;

    public /* synthetic */ pd8(ff8 ff8Var, byte b) {
        this.a = b;
        this.b = ff8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        ff8 ff8Var = this.b;
        switch (b) {
            case 0:
                if (!ff8Var.p0(true)) {
                    t06 I = t06.I(ff8Var.k0.w, ff8Var.c0, view);
                    I.b(R.drawable.msg_edit, ii6.M0(2131748528, null), new md8(ff8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, ii6.M0(2131748527, null), new md8(ff8Var, (byte) 7), ff8Var.l3 > 0);
                    I.Y(5);
                    I.l0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                ff8Var.m0.j(ff8Var.p0(false));
                break;
        }
        return true;
    }
}
