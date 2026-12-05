// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gb8 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc8 b;

    public /* synthetic */ gb8(wc8 wc8Var, byte b) {
        this.a = b;
        this.b = wc8Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        wc8 wc8Var = this.b;
        switch (b) {
            case 0:
                if (!wc8Var.x0(true)) {
                    ny5 I = ny5.I(wc8Var.D0.w, wc8Var.v0, view);
                    I.b(R.drawable.msg_edit, ag6.M0(2131748553, null), new db8(wc8Var, (byte) 6), false);
                    I.l(R.drawable.menu_delete_paid, ag6.M0(2131748552, null), new db8(wc8Var, (byte) 7), wc8Var.E3 > 0);
                    I.Y(5);
                    I.k0 = true;
                    I.c0();
                    break;
                } else {
                    break;
                }
            default:
                wc8Var.F0.j(wc8Var.x0(false));
                break;
        }
        return true;
    }
}
