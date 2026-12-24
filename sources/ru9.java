// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ru9 extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new ru9());
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        su9 su9Var = (su9) view;
        su9Var.set((TL_iv.RichMessage) ykcVar.H);
        su9Var.setTranslationLoading(ykcVar.e);
    }

    @Override // xkc
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.d == ykcVar2.d && ykcVar.H == ykcVar2.H && ykcVar.e == ykcVar2.e;
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        su9 su9Var = new su9(i, k0cVar, context);
        su9Var.setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(16.0f));
        return su9Var;
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.d == ykcVar2.d;
    }
}
