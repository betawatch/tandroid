// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                    q06 I = q06.I(bf8Var.k0.w, bf8Var.c0, view);
                    I.b(R.drawable.msg_edit, fi6.M0(2131748528, null), new id8(bf8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, fi6.M0(2131748527, null), new id8(bf8Var, (byte) 7), bf8Var.l3 > 0);
                    I.Y(5);
                    I.l0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                bf8Var.m0.j(bf8Var.p0(false));
                break;
        }
        return true;
    }
}
