// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ab2 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ jb2 b;

    public ab2(jb2 jb2Var, Context context) {
        this.b = jb2Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        jb2 jb2Var = this.b;
        if (i == -1) {
            jb2Var.finishFragment();
            return;
        }
        if (i == 1) {
            era eraVar = jb2Var.r;
            if (eraVar == null || !eraVar.y.f) {
                String K = ne2.K(jb2Var.Y, false);
                if (!jb2Var.W || TextUtils.isEmpty(K)) {
                    jb2Var.e0();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jb2Var.getResourceProvider(), this.a);
                String M0 = pf6.M0(jb2Var.b0 ? 2131748445 : 2131748443, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = ol.T2(pf6.a0(null, null, jb2Var.b0 ? 2131748446 : 2131748444, ny6.o(jb2Var.getMessagesController().N2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(pf6.M0(2131751728, null), new re1(this, (byte) 22));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                jb2Var.showDialog(pdVar);
            }
        }
    }
}
