// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class kz9 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new kz9());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ((lz9) view).h((jn0) zaeVar.H, (jz9) zaeVar.I);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new lz9(i, bqdVar, context);
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
