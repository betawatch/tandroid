// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n12 extends yef {
    static {
        yef.h(new n12());
    }

    public static zef i(CharSequence charSequence, String str) {
        zef M = zef.M(n12.class);
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        o12 o12Var = (o12) view;
        CharSequence charSequence = zefVar.m;
        CharSequence charSequence2 = zefVar.n;
        o12Var.b.setText(charSequence);
        o12Var.c.setText(charSequence2);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new o12(context, aveVar);
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
