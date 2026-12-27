// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ev9 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new ev9());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        ((fv9) view).j((jn0) zaeVar.H, (oy9) zaeVar.I);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        fv9 fv9Var = new fv9(i, bqdVar, context);
        fv9Var.setBackground(new cx9(fqd.u0(fqd.X5, bqdVar)));
        return fv9Var;
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
