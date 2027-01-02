// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e74 extends yef {
    static {
        yef.h(new e74());
    }

    public static zef i(String str, CharSequence charSequence, int i) {
        zef M = zef.M(e74.class);
        M.b = false;
        M.A = i;
        M.m = str;
        M.n = charSequence;
        return M;
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        ((f74) view).a(zefVar.A, zefVar.m, zefVar.n);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new f74(0, aveVar, context);
    }
}
