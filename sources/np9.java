// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class np9 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new np9());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        op9 op9Var = (op9) view;
        nm0 nm0Var = (nm0) v6fVar.H;
        fr9 fr9Var = (fr9) v6fVar.I;
        op9Var.a = nm0Var;
        op9Var.w = fr9Var;
        op9Var.x = fj6.a0;
        op9Var.c(nm0Var);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new op9(context, uleVar);
    }

    @Override // u6f
    public final boolean f() {
        return false;
    }
}
