// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ij1 extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new ij1());
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        jj1 jj1Var = (jj1) view;
        CharSequence charSequence = zaeVar.m;
        CharSequence charSequence2 = zaeVar.n;
        jj1Var.setText(charSequence);
        jj1Var.r.setText(charSequence2);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new jj1(context, bqdVar);
    }

    @Override // yae
    public final boolean f() {
        return false;
    }
}
