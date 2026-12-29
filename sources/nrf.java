// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class nrf extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new nrf());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ((orf) view).a(v6fVar.k, v6fVar.m, v6fVar.n);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new orf(context, uleVar);
    }

    @Override // u6f
    public final boolean f() {
        return false;
    }

    @Override // u6f
    public final boolean g() {
        return true;
    }
}
