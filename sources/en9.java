// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class en9 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new en9());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ((fn9) view).h((hm0) affVar.H, (dn9) affVar.I);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new fn9(i, wueVar, context);
    }

    @Override // zef
    public final boolean f() {
        return false;
    }
}
