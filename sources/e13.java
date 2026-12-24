// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class e13 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new e13());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        rda rdaVar = (rda) view;
        rdaVar.w = (TLRPC.TL_help_country) ykcVar.H;
        rdaVar.f();
        rdaVar.setDivider(z);
        rdaVar.c(ykcVar.e, false);
    }

    @Override // xkc
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.K(ykcVar2);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        rda rdaVar = new rda(context, k0cVar);
        rdaVar.setBackground(null);
        return rdaVar;
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.L(ykcVar2);
    }
}
