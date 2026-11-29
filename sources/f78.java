// default package

import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f78 implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x88 b;

    public /* synthetic */ f78(x88 x88Var, byte b) {
        this.a = b;
        this.b = x88Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        byte b = this.a;
        x88 x88Var = this.b;
        switch (b) {
            case 0:
                if (!x88Var.v0(true)) {
                    bw5 G = bw5.G(x88Var.z0.w, x88Var.r0, view);
                    G.b(R.drawable.msg_edit, nd6.M0(2131748532, null), new c78(x88Var, (byte) 6), false);
                    G.k(R.drawable.menu_delete_paid, nd6.M0(2131748531, null), new c78(x88Var, (byte) 7), x88Var.A3 > 0);
                    G.W(5);
                    G.a0 = true;
                    G.a0();
                    break;
                } else {
                    break;
                }
            default:
                x88Var.B0.j(x88Var.v0(false));
                break;
        }
        return true;
    }
}
