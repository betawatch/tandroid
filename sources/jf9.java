// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class jf9 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new jf9());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        ((kf9) view).j((em0) zefVar.H, (ji9) zefVar.I);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        kf9 kf9Var = new kf9(i, aveVar, context);
        kf9Var.setBackground(new zg9(eve.u0(eve.X5, aveVar)));
        return kf9Var;
    }

    @Override // yef
    public final boolean f() {
        return false;
    }
}
