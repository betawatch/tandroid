// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dma extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new dma());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        Object obj = v6fVar.H;
        if (obj instanceof i29) {
            i29 i29Var = (i29) obj;
            ((fma) view).b(v6fVar.m, i29Var.d, i29Var.e, z);
        } else if (obj instanceof zj7) {
            ((fma) view).a(v6fVar.m, ((zj7) obj).b, true, z);
        }
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new fma(context);
    }
}
