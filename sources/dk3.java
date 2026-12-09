// default package

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dk3 implements ji5, ye9 {
    public final /* synthetic */ bm3 a;

    public /* synthetic */ dk3(bm3 bm3Var) {
        this.a = bm3Var;
    }

    @Override // ji5
    public final void a(ki5 ki5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ll7.a(-j, 0L));
        bm3 bm3Var = this.a;
        vl3 vl3Var = bm3Var.E2;
        if (bm3Var.D2) {
            bm3Var.removeSelfFromStack();
        }
        vl3Var.r(bm3Var, arrayList, null, true, bm3Var.L2, bm3Var.M2, bm3Var.N2, null);
    }

    @Override // ye9
    public final boolean c(float f, float f2, int i, View view) {
        boolean z = view instanceof m39;
        bm3 bm3Var = this.a;
        if (z) {
            m39 m39Var = (m39) view;
            if (m39Var.o0) {
                bm3Var.i5(m39Var.getDialogId(), view);
                return true;
            }
        }
        il3 il3Var = bm3Var.D0;
        t3a t3aVar = il3Var.b0;
        return bm3Var.D4(view, i, f, il3Var.e0);
    }

    @Override // ye9
    public final void j() {
        Point point = bm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override // ye9
    public final void o(float f) {
        Point point = bm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
