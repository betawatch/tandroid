// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sc8 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie8 b;

    public /* synthetic */ sc8(ie8 ie8Var, byte b) {
        this.a = b;
        this.b = ie8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        ie8 ie8Var = this.b;
        switch (b) {
            case 0:
                if (!ie8Var.p0(true)) {
                    wz5 I = wz5.I(ie8Var.j0.w, ie8Var.b0, view);
                    I.b(R.drawable.msg_edit, kh6.M0(2131748545, null), new pc8(ie8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, kh6.M0(2131748544, null), new pc8(ie8Var, (byte) 7), ie8Var.k3 > 0);
                    I.Y(5);
                    I.l0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                ie8Var.l0.j(ie8Var.p0(false));
                break;
        }
        return true;
    }
}
