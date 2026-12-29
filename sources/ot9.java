// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ot9 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new ot9());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        pt9 pt9Var = (pt9) view;
        pt9Var.set((qoc) v6fVar.H);
        pt9Var.setTranslationLoading(v6fVar.e);
    }

    @Override // u6f
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.d == v6fVar2.d && v6fVar.H == v6fVar2.H && v6fVar.e == v6fVar2.e;
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        pt9 pt9Var = new pt9(i, uleVar, context);
        pt9Var.setPadding(nm.M(20.0f), 0, nm.M(20.0f), nm.M(16.0f));
        return pt9Var;
    }

    @Override // u6f
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.d == v6fVar2.d;
    }
}
