// default package

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cj3 implements qe5, l99 {
    public final /* synthetic */ bl3 a;

    public /* synthetic */ cj3(bl3 bl3Var) {
        this.a = bl3Var;
    }

    @Override // qe5
    public final void a(re5 re5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(mh7.a(-j, 0L));
        bl3 bl3Var = this.a;
        vk3 vk3Var = bl3Var.E2;
        if (bl3Var.D2) {
            bl3Var.removeSelfFromStack();
        }
        vk3Var.q(bl3Var, arrayList, null, true, bl3Var.L2, bl3Var.M2, bl3Var.N2, null);
    }

    @Override // l99
    public final void g() {
        Point point = hm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override // l99
    public final boolean h(float f, float f2, int i, View view) {
        boolean z = view instanceof rx8;
        bl3 bl3Var = this.a;
        if (z) {
            rx8 rx8Var = (rx8) view;
            if (rx8Var.p0) {
                bl3Var.i5(rx8Var.getDialogId(), view);
                return true;
            }
        }
        hk3 hk3Var = bl3Var.D0;
        az9 az9Var = hk3Var.b0;
        return bl3Var.D4(view, i, f, hk3Var.e0);
    }

    @Override // l99
    public final void i(float f) {
        Point point = hm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
