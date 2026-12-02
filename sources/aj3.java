// default package

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class aj3 implements wf5, lb9 {
    public final /* synthetic */ yk3 a;

    public /* synthetic */ aj3(yk3 yk3Var) {
        this.a = yk3Var;
    }

    @Override // wf5
    public final void a(xf5 xf5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ui7.a(-j, 0L));
        yk3 yk3Var = this.a;
        sk3 sk3Var = yk3Var.E2;
        if (yk3Var.D2) {
            yk3Var.removeSelfFromStack();
        }
        sk3Var.q(yk3Var, arrayList, null, true, yk3Var.L2, yk3Var.M2, yk3Var.N2, null);
    }

    @Override // lb9
    public final void g() {
        Point point = gl.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override // lb9
    public final boolean h(float f, float f2, int i, View view) {
        boolean z = view instanceof uz8;
        yk3 yk3Var = this.a;
        if (z) {
            uz8 uz8Var = (uz8) view;
            if (uz8Var.p0) {
                yk3Var.i5(uz8Var.getDialogId(), view);
                return true;
            }
        }
        fk3 fk3Var = yk3Var.D0;
        c1a c1aVar = fk3Var.b0;
        return yk3Var.D4(view, i, f, fk3Var.e0);
    }

    @Override // lb9
    public final void l(float f) {
        Point point = gl.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
