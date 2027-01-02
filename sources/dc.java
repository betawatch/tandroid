// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dc extends yef {
    static {
        yef.h(new dc());
    }

    public static zef i(int i, String str, String str2) {
        zef M = zef.M(dc.class);
        M.k = i;
        M.m = str;
        M.n = str2;
        return M;
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        ((ec) view).a(zefVar.k, zefVar.m, zefVar.n);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new ec(aveVar, context, false);
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
