// default package

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eb5 implements va5, fo0, ea5 {
    public final va5 a;
    public rq9 c;
    public jx3 d;
    public int e;
    public va5 f;
    public r95 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final cp9 w = new cp9(0, false);
    public final RenderNode b = sx1.k();

    public eb5(va5 va5Var) {
        this.a = va5Var;
    }

    @Override // ea5
    public final int a() {
        r95 r95Var = this.h;
        if (r95Var == null) {
            r95Var = null;
        }
        if (r95Var != null) {
            return r95Var.a();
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

    @Override // ea5
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        jx3 jx3Var;
        r95 r95Var = this.h;
        if (r95Var == null) {
            r95Var = null;
        }
        if (this.f != null || r95Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            va5 va5Var = this.f;
            if (va5Var != null) {
                float f4 = i << 1;
                va5Var.h(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (r95Var == null && Build.VERSION.SDK_INT >= 31 && (jx3Var = this.d) != null) {
                jx3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (r95Var != null) {
            r95Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override // ea5
    public final int f() {
        jx3 jx3Var;
        hx3 hx3Var;
        r95 r95Var = this.h;
        if (r95Var == null) {
            r95Var = null;
        }
        if (r95Var != null) {
            return r95Var.f();
        }
        if (Build.VERSION.SDK_INT < 31 || (jx3Var = this.d) == null) {
            return 1;
        }
        int i = this.e;
        if (!jx3Var.a || jx3Var.k == 0) {
            return 1;
        }
        ix3 ix3Var = (ix3) jx3Var.j.get(0);
        return ((i == -2 || i == -4) && (hx3Var = ix3Var.c) != null) ? hx3Var.e : ix3Var.b.e;
    }

    @Override // ea5
    public final int g() {
        r95 r95Var = this.h;
        if (r95Var == null) {
            r95Var = null;
        }
        if (r95Var != null) {
            return r95Var.g();
        }
        return 0;
    }

    @Override // va5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            va5 va5Var = this.a;
            if (va5Var != null) {
                va5Var.h(f, f2, f3, f4, canvas);
                return;
            }
            return;
        }
        if (this.r) {
            ujd.a();
            return;
        }
        va5 va5Var2 = this.f;
        if (va5Var2 != null) {
            va5Var2.h(f, f2, f3, f4, canvas);
        }
        canvas.save();
        if (!this.n) {
            canvas.clipRect(f, f2, f3, f4);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            r95 r95Var = this.h;
            if (r95Var != null) {
                r95Var.h(f, f2, f3, f4, canvas);
            } else {
                jx3 jx3Var = this.d;
                if (jx3Var != null) {
                    jx3Var.c(canvas, this.e);
                }
            }
            canvas.restore();
        }
        canvas.drawRenderNode(this.b);
        canvas.restore();
    }

    @Override // ea5
    public final boolean i() {
        return f() > 1;
    }

    public final RecordingCanvas j(int i, int i2) {
        if (this.r) {
            ujd.a();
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
            ujd.a();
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
