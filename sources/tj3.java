// default package

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class tj3 implements rg5, dc9 {
    public final /* synthetic */ rl3 a;

    public /* synthetic */ tj3(rl3 rl3Var) {
        this.a = rl3Var;
    }

    @Override // rg5
    public final void a(sg5 sg5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(oj7.a(-j, 0L));
        rl3 rl3Var = this.a;
        ll3 ll3Var = rl3Var.E2;
        if (rl3Var.D2) {
            rl3Var.removeSelfFromStack();
        }
        ll3Var.r(rl3Var, arrayList, null, true, rl3Var.L2, rl3Var.M2, rl3Var.N2, null);
    }

    @Override // dc9
    public final void g() {
        Point point = ol.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override // dc9
    public final boolean h(float f, float f2, int i, View view) {
        boolean z = view instanceof l09;
        rl3 rl3Var = this.a;
        if (z) {
            l09 l09Var = (l09) view;
            if (l09Var.p0) {
                rl3Var.i5(l09Var.getDialogId(), view);
                return true;
            }
        }
        yk3 yk3Var = rl3Var.D0;
        s1a s1aVar = yk3Var.b0;
        return rl3Var.D4(view, i, f, yk3Var.e0);
    }

    @Override // dc9
    public final void l(float f) {
        Point point = ol.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
