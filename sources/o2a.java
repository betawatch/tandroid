// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class o2a extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new o2a());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ((q2a) view).d((jn0) zaeVar.H, (n2a) zaeVar.I, zaeVar.s);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        q2a q2aVar = new q2a(context, bqdVar);
        q2aVar.setBackground(new cx9(fqd.u0(fqd.X5, bqdVar)));
        return q2aVar;
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
