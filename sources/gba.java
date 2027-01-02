// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gba extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new gba());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        Object obj = zefVar.H;
        if (obj instanceof zt8) {
            zt8 zt8Var = (zt8) obj;
            ((iba) view).b(zefVar.m, zt8Var.d, zt8Var.e, z);
        } else if (obj instanceof ed7) {
            ((iba) view).a(zefVar.m, ((ed7) obj).b, true, z);
        }
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new iba(context);
    }
}
