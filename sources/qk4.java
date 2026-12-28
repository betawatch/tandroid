// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qk4 implements ze9, af9 {
    public final /* synthetic */ bl4 a;

    public /* synthetic */ qk4(bl4 bl4Var) {
        this.a = bl4Var;
    }

    @Override // ze9
    public final void e(float f, float f2, int i, View view) {
        vk4 vk4Var;
        bl4 bl4Var = this.a;
        if (bl4Var.N.c()) {
            yk4 yk4Var = (yk4) view;
            if (!bl4Var.n) {
                if (i != bl4Var.O || (vk4Var = bl4Var.N) == null) {
                    bl4Var.i(yk4Var.b, i);
                    return;
                } else {
                    vk4Var.f();
                    return;
                }
            }
            if (i != 0) {
                int M = nm.M(6.0f);
                RectF rectF = yk4Var.f;
                float f3 = M;
                if (rectF.left - f3 >= f || rectF.right + f3 <= f) {
                    return;
                }
                bl4Var.N.i(yk4Var.b.a);
            }
        }
    }

    @Override // af9
    public final boolean f(int i, View view) {
        bl4 bl4Var = this.a;
        if (!bl4Var.N.c() || bl4Var.n || !bl4Var.N.g((yk4) view)) {
            return false;
        }
        bl4Var.J.j1(true);
        return true;
    }

    @Override // ze9
    public final boolean z(View view) {
        return false;
    }

    @Override // ze9
    public final void r(View view, float f, float f2) {
    }
}
