// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class kh1 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new kh1());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        lh1 lh1Var = (lh1) view;
        CharSequence charSequence = affVar.m;
        CharSequence charSequence2 = affVar.n;
        lh1Var.setText(charSequence);
        lh1Var.r.setText(charSequence2);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new lh1(context, wueVar);
    }

    @Override // zef
    public final boolean f() {
        return false;
    }
}
