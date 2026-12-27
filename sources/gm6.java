// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gm6 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new gm6());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ((hm6) view).set((mm6) zaeVar.H);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        hm6 hm6Var = new hm6(i, context, false);
        hm6Var.setLayoutParams(new co9(-2, -2));
        return hm6Var;
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.H == zaeVar2.H;
    }
}
