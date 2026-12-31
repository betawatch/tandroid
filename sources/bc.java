// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bc extends zef {
    static {
        zef.h(new bc());
    }

    public static aff i(int i, int i2, CharSequence charSequence, String str) {
        aff M = aff.M(bc.class);
        M.d = i;
        M.A = i2;
        M.k = R.drawable.filled_earn_stars;
        M.m = charSequence;
        M.n = str;
        return M;
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ((cc) view).a(affVar.A, affVar.k, affVar.m, affVar.n);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new cc(context, wueVar);
    }
}
