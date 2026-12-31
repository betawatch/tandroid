// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a22 extends zef {
    static {
        zef.h(new a22());
    }

    public static aff i(CharSequence charSequence, String str) {
        aff M = aff.M(a22.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        b22 b22Var = (b22) view;
        CharSequence charSequence = affVar.m;
        CharSequence charSequence2 = affVar.n;
        b22Var.b.setText(charSequence);
        b22Var.c.setText(charSequence2);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new b22(context, wueVar);
    }

    @Override // zef
    public final boolean f() {
        return false;
    }
}
