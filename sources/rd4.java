// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rd4 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new rd4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        yd4 yd4Var = (yd4) view;
        yd4Var.f0 = z;
        yd4Var.setHost(l8fVar instanceof ud4 ? (ud4) l8fVar : null);
        if (yd4Var.N0 != 0.0f) {
            yd4Var.N0 = 0.0f;
            yd4Var.invalidate();
        }
        yd4Var.setScrimHidden(false);
        yd4Var.x((dc7) v6fVar.H, (ArrayList) v6fVar.I);
        yd4Var.invalidate();
    }

    @Override // u6f
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.H == v6fVar2.H && Objects.equals(v6fVar.I, v6fVar2.I) && v6fVar.j == v6fVar2.j;
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new yd4(i, uleVar, context);
    }

    @Override // u6f
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.d == v6fVar2.d && v6fVar.C == v6fVar2.C;
    }
}
