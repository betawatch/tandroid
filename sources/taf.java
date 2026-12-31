// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class taf extends zef {
    static {
        zef.h(new taf());
    }

    public static aff i(int i, String str, String str2, String str3, raf rafVar) {
        return j(i, str, str2, str3, rafVar, false, null, null);
    }

    public static aff j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, a0 a0Var) {
        aff M = aff.M(taf.class);
        M.d = i;
        M.m = str;
        M.n = str2;
        M.o = str3;
        M.E = onClickListener;
        M.e = z;
        M.F = onClickListener2;
        M.H = a0Var;
        return M;
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        uaf uafVar = (uaf) view;
        CharSequence charSequence = affVar.m;
        CharSequence charSequence2 = affVar.n;
        CharSequence charSequence3 = affVar.o;
        View.OnClickListener onClickListener = affVar.E;
        boolean z2 = affVar.e;
        View.OnClickListener onClickListener2 = affVar.F;
        Object obj = affVar.H;
        uafVar.a(charSequence, charSequence2, charSequence3, onClickListener, z2, onClickListener2, obj instanceof View.OnClickListener ? (View.OnClickListener) obj : null);
    }

    @Override // zef
    public final boolean c(aff affVar, aff affVar2) {
        return TextUtils.equals(affVar.m, affVar2.m) && TextUtils.equals(affVar.n, affVar2.n) && TextUtils.equals(affVar.o, affVar2.o) && affVar.F == affVar2.F;
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new uaf(context, wueVar);
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        return affVar.d == affVar2.d;
    }

    @Override // zef
    public final boolean f() {
        return false;
    }
}
