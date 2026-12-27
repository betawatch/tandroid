// default package

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fb5 implements wa5, fo0, fa5 {
    public final wa5 a;
    public qr9 c;
    public kx3 d;
    public int e;
    public wa5 f;
    public s95 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final bq9 w = new bq9(0, false);
    public final RenderNode b = tx1.k();

    public fb5(wa5 wa5Var) {
        this.a = wa5Var;
    }

    @Override // fa5
    public final int a() {
        s95 s95Var = this.h;
        if (s95Var == null) {
            s95Var = null;
        }
        if (s95Var != null) {
            return s95Var.a();
        }
        return 0;
    }

    @Override // fo0
    public final eo0 b() {
        eo0 eo0Var = new eo0(this, this, this);
        c(eo0Var);
        return eo0Var;
    }

    @Override // fo0
    public final void c(eo0 eo0Var) {
        this.w.add(eo0Var);
    }

    @Override // fa5
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        kx3 kx3Var;
        s95 s95Var = this.h;
        if (s95Var == null) {
            s95Var = null;
        }
        if (this.f != null || s95Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            wa5 wa5Var = this.f;
            if (wa5Var != null) {
                float f4 = i << 1;
                wa5Var.h(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (s95Var == null && Build.VERSION.SDK_INT >= 31 && (kx3Var = this.d) != null) {
                kx3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (s95Var != null) {
            s95Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override // fa5
    public final int f() {
        kx3 kx3Var;
        ix3 ix3Var;
        s95 s95Var = this.h;
        if (s95Var == null) {
            s95Var = null;
        }
        if (s95Var != null) {
            return s95Var.f();
        }
        if (Build.VERSION.SDK_INT < 31 || (kx3Var = this.d) == null) {
            return 1;
        }
        int i = this.e;
        if (!kx3Var.a || kx3Var.k == 0) {
            return 1;
        }
        jx3 jx3Var = (jx3) kx3Var.j.get(0);
        return ((i == -2 || i == -4) && (ix3Var = jx3Var.c) != null) ? ix3Var.e : jx3Var.b.e;
    }

    @Override // fa5
    public final int g() {
        s95 s95Var = this.h;
        if (s95Var == null) {
            s95Var = null;
        }
        if (s95Var != null) {
            return s95Var.g();
        }
        return 0;
    }

    @Override // wa5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            wa5 wa5Var = this.a;
            if (wa5Var != null) {
                wa5Var.h(f, f2, f3, f4, canvas);
                return;
            }
            return;
        }
        if (this.r) {
            dld.a();
            return;
        }
        wa5 wa5Var2 = this.f;
        if (wa5Var2 != null) {
            wa5Var2.h(f, f2, f3, f4, canvas);
        }
        canvas.save();
        if (!this.n) {
            canvas.clipRect(f, f2, f3, f4);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            s95 s95Var = this.h;
            if (s95Var != null) {
                s95Var.h(f, f2, f3, f4, canvas);
            } else {
                kx3 kx3Var = this.d;
                if (kx3Var != null) {
                    kx3Var.c(canvas, this.e);
                }
            }
            canvas.restore();
        }
        canvas.drawRenderNode(this.b);
        canvas.restore();
    }

    @Override // fa5
    public final boolean i() {
        return f() > 1;
    }

    public final RecordingCanvas j(int i, int i2) {
        if (this.r) {
            dld.a();
            return null;
        }
        this.r = true;
        this.b.setPosition(0, 0, i, i2);
        RecordingCanvas beginRecording = this.b.beginRecording(i, i2);
        this.s = beginRecording;
        return beginRecording;
    }

    public final void k() {
        if (!this.r) {
            dld.a();
            return;
        }
        this.b.endRecording();
        this.r = false;
        this.s = null;
    }

    public final boolean l(int i, int i2) {
        return (this.b.hasDisplayList() && this.b.getWidth() == i && this.b.getHeight() == i2) ? false : true;
    }

    public final void m(float f) {
        this.b.setRenderEffect(f > 0.0f ? RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP) : null);
    }

    public final void n(float f, RenderEffect renderEffect) {
        this.b.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP), renderEffect));
    }

    public final void o(int i, int i2) {
        this.b.setPosition(0, 0, i, i2);
    }
}
