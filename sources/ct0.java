// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ct0 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new ct0());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        dt0 dt0Var = (dt0) view;
        p3f p3fVar = (p3f) v6fVar.H;
        dt0Var.a.setText(p3fVar.b);
        dt0Var.b.setText(p3fVar.c);
        if (dt0Var.c != z) {
            dt0Var.invalidate();
        }
        dt0Var.c = z;
        dt0Var.setWillNotDraw(!z);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new dt0(context);
    }
}
