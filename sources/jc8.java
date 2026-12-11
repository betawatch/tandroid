// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class jc8 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd8 b;

    public /* synthetic */ jc8(zd8 zd8Var, byte b) {
        this.a = b;
        this.b = zd8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        zd8 zd8Var = this.b;
        switch (b) {
            case 0:
                if (!zd8Var.p0(true)) {
                    uz5 I = uz5.I(zd8Var.j0.w, zd8Var.b0, view);
                    I.b(R.drawable.msg_edit, jh6.M0(2131748537, null), new gc8(zd8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, jh6.M0(2131748536, null), new gc8(zd8Var, (byte) 7), zd8Var.k3 > 0);
                    I.Y(5);
                    I.l0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                zd8Var.l0.j(zd8Var.p0(false));
                break;
        }
        return true;
    }
}
