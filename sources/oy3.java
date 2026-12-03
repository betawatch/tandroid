// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class oy3 extends a14 {
    public final /* synthetic */ ry3 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy3(ry3 ry3Var, Context context, stb stbVar) {
        super(context, stbVar, false, false, false, true, 0, null, xtb.v0(xtb.v6, stbVar), false);
        this.g0 = ry3Var;
    }

    @Override // a14
    public final boolean h(int i) {
        int i2;
        int paddingTop;
        uy3 uy3Var;
        ry3 ry3Var = this.g0;
        hy3 hy3Var = ry3Var.b;
        qy3 qy3Var = ry3Var.c;
        vy3 vy3Var = ry3Var.f;
        int i3 = 0;
        if (this.d) {
            return false;
        }
        if (vy3Var != null && (uy3Var = vy3Var.h) != null) {
            if (uy3Var.getSelectedCategory() != null) {
                int i4 = hy3.q3;
                hy3Var.G1(0, 0);
                vy3Var.h.P1(null);
            }
            vy3Var.h.N1();
            vy3Var.b();
        }
        if (qy3Var != null) {
            qy3Var.D(null);
        }
        while (true) {
            if (i3 >= qy3Var.E.size()) {
                i2 = -1;
                break;
            }
            i2 = qy3Var.E.keyAt(i3);
            if (qy3Var.E.valueAt(i3) == i) {
                break;
            }
            i3++;
        }
        if (i2 >= 0) {
            float f = ry3Var.n;
            if (f >= 0.0f) {
                paddingTop = hy3Var.getPaddingTop();
            } else {
                f = ry3Var.b();
                ry3Var.n = f;
                paddingTop = hy3Var.getPaddingTop();
            }
            int M = ((int) (f + paddingTop)) - ol.M(102.0f);
            int i5 = hy3.q3;
            hy3Var.G1(i2, M);
        }
        return true;
    }
}
