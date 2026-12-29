// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class gg6 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new gg6());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        ((hg6) view).set((mg6) v6fVar.H);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        hg6 hg6Var = new hg6(i, context, false);
        hg6Var.setLayoutParams(new oh9(-2, -2));
        return hg6Var;
    }

    @Override // u6f
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.H == v6fVar2.H;
    }
}
