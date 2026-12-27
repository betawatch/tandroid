// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mwa extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new mwa());
    }

    public static zae i(w07 w07Var, fge fgeVar) {
        zae M = zae.M(mwa.class);
        M.H = w07Var;
        M.I = fgeVar;
        return M;
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        nwa nwaVar = (nwa) view;
        Object obj = zaeVar.H;
        if (obj instanceof hh7) {
            nwaVar.f((hh7) obj, z);
        } else if (obj instanceof w07) {
            w07 w07Var = (w07) obj;
            nwaVar.setTag(w07Var);
            nwaVar.f(w07Var.e, z);
        }
        Object obj2 = zaeVar.I;
        if (obj2 instanceof fge) {
            nwaVar.setNeedPlayMessageListener((fge) obj2);
        }
        nwaVar.e(zaeVar.e, false);
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        return zaeVar.d == zaeVar2.d && zaeVar.H == zaeVar2.H;
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        nwa nwaVar = new nwa(0, bqdVar, context);
        nwaVar.setCheckForButtonPress(true);
        return nwaVar;
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.d == zaeVar2.d && zaeVar.H == zaeVar2.H;
    }
}
