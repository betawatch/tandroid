// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ola extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new ola());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ((pla) view).set(v6fVar.A);
    }

    @Override // u6f
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.A == v6fVar2.A;
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new pla(context, uleVar);
    }

    @Override // u6f
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.d == v6fVar2.d;
    }
}
