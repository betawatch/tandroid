// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class uh1 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new uh1());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        vh1 vh1Var = (vh1) view;
        CharSequence charSequence = ykcVar.m;
        CharSequence charSequence2 = ykcVar.n;
        vh1Var.setText(charSequence);
        vh1Var.r.setText(charSequence2);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new vh1(context, k0cVar);
    }

    @Override // xkc
    public final boolean f() {
        return false;
    }
}
