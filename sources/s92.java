// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s92 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ba2 b;

    public s92(ba2 ba2Var, Context context) {
        this.b = ba2Var;
        this.a = context;
    }

    @Override // d6
    public final void b(int i) {
        ba2 ba2Var = this.b;
        if (i == -1) {
            ba2Var.finishFragment();
            return;
        }
        if (i == 1) {
            yna ynaVar = ba2Var.r;
            if (ynaVar == null || !ynaVar.y.f) {
                String K = fd2.K(ba2Var.Y, false);
                if (!ba2Var.W || TextUtils.isEmpty(K)) {
                    ba2Var.c0();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ba2Var.getResourceProvider(), this.a);
                String M0 = sc6.M0(ba2Var.b0 ? 2131748448 : 2131748446, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = gl.T2(sc6.a0(null, null, ba2Var.b0 ? 2131748449 : 2131748447, uv6.o(ba2Var.getMessagesController().N2, "/", K, new StringBuilder())));
                alertDialog$Builder.j(sc6.M0(2131751728, null), new td1(this, (byte) 22));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                ba2Var.showDialog(hdVar);
            }
        }
    }
}
