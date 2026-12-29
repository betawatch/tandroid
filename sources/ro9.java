// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ro9 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new ro9());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ((so9) view).i((nm0) v6fVar.H, (zr9) v6fVar.I);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        so9 so9Var = new so9(i, uleVar, context);
        so9Var.setBackground(new nq9(yle.u0(yle.X5, uleVar)));
        return so9Var;
    }

    @Override // u6f
    public final boolean f() {
        return false;
    }
}
