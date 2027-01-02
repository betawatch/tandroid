// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class qa6 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new qa6());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        ((ra6) view).set((wa6) zefVar.H);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        ra6 ra6Var = new ra6(i, context, false);
        ra6Var.setLayoutParams(new l89(-2, -2));
        return ra6Var;
    }

    @Override // yef
    public final boolean e(zef zefVar, zef zefVar2) {
        return zefVar.H == zefVar2.H;
    }
}
