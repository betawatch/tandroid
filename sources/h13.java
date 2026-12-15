// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class h13 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new h13());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        tba tbaVar = (tba) view;
        tbaVar.w = (TLRPC.TL_help_country) gicVar.H;
        tbaVar.f();
        tbaVar.setDivider(z);
        tbaVar.c(gicVar.e, false);
    }

    @Override // fic
    public final boolean c(gic gicVar, gic gicVar2) {
        return gicVar.K(gicVar2);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        tba tbaVar = new tba(context, yxbVar);
        tbaVar.setBackground(null);
        return tbaVar;
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        return gicVar.L(gicVar2);
    }
}
