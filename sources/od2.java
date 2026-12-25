// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class od2 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ xd2 b;

    public od2(xd2 xd2Var, Context context) {
        this.b = xd2Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        xd2 xd2Var = this.b;
        if (i == -1) {
            xd2Var.finishFragment();
            return;
        }
        if (i == 1) {
            y3b y3bVar = xd2Var.r;
            if (y3bVar == null || !y3bVar.y.f) {
                String K = fh2.K(xd2Var.b0, false);
                if (!xd2Var.Z || TextUtils.isEmpty(K)) {
                    xd2Var.m0();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xd2Var.getResourceProvider(), this.a);
                String M0 = uo6.M0(xd2Var.e0 ? 2131748341 : 2131748339, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = cn.W2(uo6.a0(null, null, xd2Var.e0 ? 2131748342 : 2131748340, jz6.p(xd2Var.getMessagesController().S2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(uo6.M0(2131751694, null), new ye1(this, (byte) 24));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                xd2Var.showDialog(efVar);
            }
        }
    }
}
