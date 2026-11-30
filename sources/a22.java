// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class a22 extends sac {
    static {
        sac.h(new a22());
    }

    public static tac i(CharSequence charSequence, String str) {
        tac K = tac.K(a22.class);
        K.m = str;
        K.n = charSequence;
        return K;
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        b22 b22Var = (b22) view;
        CharSequence charSequence = tacVar.m;
        CharSequence charSequence2 = tacVar.n;
        b22Var.b.setText(charSequence);
        b22Var.c.setText(charSequence2);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new b22(context, kqbVar);
    }

    @Override // sac
    public final boolean f() {
        return false;
    }
}
