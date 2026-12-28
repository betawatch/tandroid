// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qd4 extends c3f {
    public static final /* synthetic */ int b = 0;

    static {
        c3f.h(new qd4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        xd4 xd4Var = (xd4) view;
        xd4Var.f0 = z;
        xd4Var.setHost(t4fVar instanceof td4 ? (td4) t4fVar : null);
        if (xd4Var.N0 != 0.0f) {
            xd4Var.N0 = 0.0f;
            xd4Var.invalidate();
        }
        xd4Var.setScrimHidden(false);
        xd4Var.x((xa7) d3fVar.H, (ArrayList) d3fVar.I);
        xd4Var.invalidate();
    }

    @Override // c3f
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.H == d3fVar2.H && Objects.equals(d3fVar.I, d3fVar2.I) && d3fVar.j == d3fVar2.j;
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new xd4(i, wieVar, context);
    }

    @Override // c3f
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.d == d3fVar2.d && d3fVar.C == d3fVar2.C;
    }
}
