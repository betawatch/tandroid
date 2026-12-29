// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uc4 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new uc4());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        vc4 vc4Var = (vc4) view;
        vc4Var.a((juc) v6fVar.H, z, v6fVar.u, false);
        vc4Var.f.a(v6fVar.u, false);
        vc4Var.setAddOnClickListener(v6fVar.E);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new vc4(context, uleVar);
    }
}
