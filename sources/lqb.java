// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lqb extends yae {
    public static final /* synthetic */ int c = 0;
    public hv2 b;

    static {
        yae.h(new lqb());
    }

    @Override // yae
    public final void a(pn9 pn9Var, View view, zae zaeVar) {
        ((w0b) view).l(zaeVar != null && zaeVar.h, false);
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        w0b w0bVar = (w0b) view;
        w0bVar.k(zaeVar.w, (hh7) zaeVar.H, false);
        w0bVar.j(zaeVar.e, false);
        w0bVar.l(zaeVar.h, false);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        if (this.b == null) {
            this.b = new hv2(context, bqdVar);
        }
        w0b w0bVar = new w0b(context, this.b, i);
        w0bVar.A0 = true;
        w0bVar.h0 = true;
        return w0bVar;
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.r == zaeVar2.r && zaeVar.e == zaeVar2.e && zaeVar.C == zaeVar2.C;
    }
}
