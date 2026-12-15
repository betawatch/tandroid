// default package

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class m55 implements d55, sm0, m45 {
    public final d55 a;
    public fj9 c;
    public st3 d;
    public int e;
    public d55 f;
    public z35 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final qh9 w = new qh9(0, false);
    public final RenderNode b = iw1.k();

    public m55(d55 d55Var) {
        this.a = d55Var;
    }

    @Override // d55
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            d55 d55Var = this.a;
            if (d55Var != null) {
                d55Var.J(f, f2, f3, f4, canvas);
                return;
            }
            return;
        }
        if (this.r) {
            prb.a();
            return;
        }
        d55 d55Var2 = this.f;
        if (d55Var2 != null) {
            d55Var2.J(f, f2, f3, f4, canvas);
        }
        canvas.save();
        if (!this.n) {
            canvas.clipRect(f, f2, f3, f4);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            z35 z35Var = this.h;
            if (z35Var != null) {
                z35Var.J(f, f2, f3, f4, canvas);
            } else {
                st3 st3Var = this.d;
                if (st3Var != null) {
                    st3Var.c(canvas, this.e);
                }
            }
            canvas.restore();
        }
        canvas.drawRenderNode(this.b);
        canvas.restore();
    }

    @Override // m45
    public final int a() {
        z35 z35Var = this.h;
        if (z35Var == null) {
            z35Var = null;
        }
        if (z35Var != null) {
            return z35Var.a();
        }
        return 0;
    }

    @Override // sm0
    public final rm0 b() {
        rm0 rm0Var = new rm0(this, this, this);
        c(rm0Var);
        return rm0Var;
    }

    @Override // sm0
    public final void c(rm0 rm0Var) {
        this.w.add(rm0Var);
    }

    @Override // m45
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        st3 st3Var;
        z35 z35Var = this.h;
        if (z35Var == null) {
            z35Var = null;
        }
        if (this.f != null || z35Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            d55 d55Var = this.f;
            if (d55Var != null) {
                float f4 = i << 1;
                d55Var.J(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (z35Var == null && Build.VERSION.SDK_INT >= 31 && (st3Var = this.d) != null) {
                st3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (z35Var != null) {
            z35Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override // m45
    public final int e() {
        st3 st3Var;
        qt3 qt3Var;
        z35 z35Var = this.h;
        if (z35Var == null) {
            z35Var = null;
        }
        if (z35Var != null) {
            return z35Var.e();
        }
        if (Build.VERSION.SDK_INT < 31 || (st3Var = this.d) == null) {
            return 1;
        }
        int i = this.e;
        if (!st3Var.a || st3Var.k == 0) {
            return 1;
        }
        rt3 rt3Var = (rt3) st3Var.j.get(0);
        return ((i == -2 || i == -4) && (qt3Var = rt3Var.c) != null) ? qt3Var.e : rt3Var.b.e;
    }

    @Override // m45
    public final int f() {
        z35 z35Var = this.h;
        if (z35Var == null) {
            z35Var = null;
        }
        if (z35Var != null) {
            return z35Var.f();
        }
        return 0;
    }

    @Override // m45
    public final boolean g() {
        return e() > 1;
    }

    public final RecordingCanvas h(int i, int i2) {
        if (this.r) {
            prb.a();
            return null;
        }
        this.r = true;
        this.b.setPosition(0, 0, i, i2);
        RecordingCanvas beginRecording = this.b.beginRecording(i, i2);
        this.s = beginRecording;
        return beginRecording;
    }

    public final void i() {
        if (!this.r) {
            prb.a();
            return;
        }
        this.b.endRecording();
        this.r = false;
        this.s = null;
    }

    public final boolean j(int i, int i2) {
        return (this.b.hasDisplayList() && this.b.getWidth() == i && this.b.getHeight() == i2) ? false : true;
    }

    public final void k(float f) {
        this.b.setRenderEffect(f > 0.0f ? RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP) : null);
    }

    public final void l(float f, RenderEffect renderEffect) {
        this.b.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP), renderEffect));
    }

    public final void m(int i, int i2) {
        this.b.setPosition(0, 0, i, i2);
    }
}
