// default package

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q35 implements l35, mm0, u25 {
    public final l35 a;
    public gh9 c;
    public at3 d;
    public int e;
    public l35 f;
    public g25 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final qf9 w = new qf9(0, false);
    public final RenderNode b = cm1.k();

    public q35(l35 l35Var) {
        this.a = l35Var;
    }

    @Override // l35
    public final void B(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            l35 l35Var = this.a;
            if (l35Var != null) {
                l35Var.B(f, f2, f3, f4, canvas);
                return;
            }
            return;
        }
        if (this.r) {
            fpb.b();
            return;
        }
        l35 l35Var2 = this.f;
        if (l35Var2 != null) {
            l35Var2.B(f, f2, f3, f4, canvas);
        }
        canvas.save();
        if (!this.n) {
            canvas.clipRect(f, f2, f3, f4);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            g25 g25Var = this.h;
            if (g25Var != null) {
                g25Var.B(f, f2, f3, f4, canvas);
            } else {
                at3 at3Var = this.d;
                if (at3Var != null) {
                    at3Var.c(canvas, this.e);
                }
            }
            canvas.restore();
        }
        canvas.drawRenderNode(this.b);
        canvas.restore();
    }

    @Override // u25
    public final int a() {
        g25 g25Var = this.h;
        if (g25Var == null) {
            g25Var = null;
        }
        if (g25Var != null) {
            return g25Var.a();
        }
        return 0;
    }

    @Override // mm0
    public final lm0 b() {
        lm0 lm0Var = new lm0(this, this, this);
        c(lm0Var);
        return lm0Var;
    }

    @Override // mm0
    public final void c(lm0 lm0Var) {
        this.w.add(lm0Var);
    }

    @Override // u25
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        at3 at3Var;
        g25 g25Var = this.h;
        if (g25Var == null) {
            g25Var = null;
        }
        if (this.f != null || g25Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            l35 l35Var = this.f;
            if (l35Var != null) {
                float f4 = i << 1;
                l35Var.B(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (g25Var == null && Build.VERSION.SDK_INT >= 31 && (at3Var = this.d) != null) {
                at3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (g25Var != null) {
            g25Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override // u25
    public final int e() {
        at3 at3Var;
        ys3 ys3Var;
        g25 g25Var = this.h;
        if (g25Var == null) {
            g25Var = null;
        }
        if (g25Var != null) {
            return g25Var.e();
        }
        if (Build.VERSION.SDK_INT < 31 || (at3Var = this.d) == null) {
            return 1;
        }
        int i = this.e;
        if (!at3Var.a || at3Var.k == 0) {
            return 1;
        }
        zs3 zs3Var = (zs3) at3Var.j.get(0);
        return ((i == -2 || i == -4) && (ys3Var = zs3Var.c) != null) ? ys3Var.e : zs3Var.b.e;
    }

    @Override // u25
    public final int f() {
        g25 g25Var = this.h;
        if (g25Var == null) {
            g25Var = null;
        }
        if (g25Var != null) {
            return g25Var.f();
        }
        return 0;
    }

    @Override // u25
    public final boolean g() {
        return e() > 1;
    }

    public final RecordingCanvas h(int i, int i2) {
        if (this.r) {
            fpb.b();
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
            fpb.b();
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
