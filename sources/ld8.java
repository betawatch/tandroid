// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ld8 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf8 b;

    public /* synthetic */ ld8(bf8 bf8Var, byte b) {
        this.a = b;
        this.b = bf8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                if (!bf8Var.p0(true)) {
                    g16 I = g16.I(bf8Var.n0.w, bf8Var.f0, view);
                    I.b(R.drawable.msg_edit, ki6.M0(2131748449, null), new id8(bf8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, ki6.M0(2131748448, null), new id8(bf8Var, (byte) 7), bf8Var.o3 > 0);
                    I.Y(5);
                    I.l0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                bf8Var.p0.j(bf8Var.p0(false));
                break;
        }
        return true;
    }
}
