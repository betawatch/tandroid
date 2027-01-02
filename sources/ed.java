// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ed extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new ed());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        ((fd) view).a((yfd) zefVar.H, null, false, zefVar.e, zefVar.A == 1, z);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new fd(i, aveVar, context);
    }
}
