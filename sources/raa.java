// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class raa extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new raa());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        ((saa) view).set(zefVar.A);
    }

    @Override // yef
    public final boolean c(zef zefVar, zef zefVar2) {
        return zefVar.A == zefVar2.A;
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new saa(context, aveVar);
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return zefVar.d == zefVar2.d;
    }
}
