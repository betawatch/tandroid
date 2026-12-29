// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ln2 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new ln2());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        view.requestLayout();
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        mn2 mn2Var = new mn2(context, uleVar, (byte) 0);
        mn2Var.setIsSingleCell(true);
        mn2Var.setViewType(35);
        return mn2Var;
    }

    @Override // u6f
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.d == v6fVar2.d;
    }

    @Override // u6f
    public final boolean f() {
        return false;
    }
}
