// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class so2 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new so2());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        long j = affVar.C;
        ((to2) view).a((int) j, (int) (j >>> 32), affVar.k, affVar.m, affVar.o, affVar.r);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new to2(wueVar, context, false);
    }
}
