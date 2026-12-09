// default package

import android.graphics.Color;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p05 implements im0 {
    public float a;
    public final Object b;

    public p05(wm0 wm0Var) {
        this.a = 1.0f;
        this.b = wm0Var;
    }

    @Override // im0
    public final int C0() {
        wm0 wm0Var = (wm0) this.b;
        return wm0Var.a(wm0Var.d);
    }

    @Override // im0
    public final int E1() {
        wm0 wm0Var = (wm0) this.b;
        int a = wm0Var.a(wm0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return vo2.o(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override // im0
    public final float G0() {
        return ((wm0) this.b).r;
    }

    @Override // im0
    public final float I0() {
        return ((wm0) this.b).n;
    }

    @Override // im0
    public final int U() {
        wm0 wm0Var = (wm0) this.b;
        return wm0Var.a(wm0Var.c);
    }

    @Override // im0
    public final int Z1() {
        wm0 wm0Var = (wm0) this.b;
        return wm0Var.a(wm0Var.e);
    }

    @Override // im0
    public final int p0() {
        return 0;
    }

    @Override // im0
    public final float q1() {
        return 0.0f;
    }

    @Override // im0
    public final int r1() {
        return 0;
    }

    public p05(np5 np5Var, float f) {
        this.b = np5Var;
        this.a = f;
    }
}
