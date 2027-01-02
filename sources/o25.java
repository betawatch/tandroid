// default package

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o25 implements f25, an0, o15 {
    public final f25 a;
    public ab9 c;
    public kr3 d;
    public int e;
    public f25 f;
    public b15 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final l99 w = new l99(0, false);
    public final RenderNode b = mu1.k();

    public o25(f25 f25Var) {
        this.a = f25Var;
    }

    @Override // o15
    public final int a() {
        b15 b15Var = this.h;
        if (b15Var == null) {
            b15Var = null;
        }
        if (b15Var != null) {
            return b15Var.a();
        }
        return 0;
    }

    @Override // an0
    public final zm0 b() {
        zm0 zm0Var = new zm0(this, this, this);
        c(zm0Var);
        return zm0Var;
    }

    @Override // an0
    public final void c(zm0 zm0Var) {
        this.w.add(zm0Var);
    }

    @Override // o15
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
        kr3 kr3Var;
        b15 b15Var = this.h;
        if (b15Var == null) {
            b15Var = null;
        }
        if (this.f != null || b15Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            f25 f25Var = this.f;
            if (f25Var != null) {
                float f4 = i << 1;
                f25Var.f(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (b15Var == null && Build.VERSION.SDK_INT >= 31 && (kr3Var = this.d) != null) {
                kr3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (b15Var != null) {
            b15Var.e(f, f2, i, canvas, rectF);
        }
    }

    @Override // f25
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            f25 f25Var = this.a;
            if (f25Var != null) {
                f25Var.f(f, f2, f3, f4, canvas);
                return;
            }
            return;
        }
        if (this.r) {
            fce.a();
            return;
        }
        f25 f25Var2 = this.f;
        if (f25Var2 != null) {
            f25Var2.f(f, f2, f3, f4, canvas);
        }
        canvas.save();
        if (!this.n) {
            canvas.clipRect(f, f2, f3, f4);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            b15 b15Var = this.h;
            if (b15Var != null) {
                b15Var.f(f, f2, f3, f4, canvas);
            } else {
                kr3 kr3Var = this.d;
                if (kr3Var != null) {
                    kr3Var.c(canvas, this.e);
                }
            }
            canvas.restore();
        }
        canvas.drawRenderNode(this.b);
        canvas.restore();
    }

    @Override // o15
    public final int g() {
        kr3 kr3Var;
        ir3 ir3Var;
        b15 b15Var = this.h;
        if (b15Var == null) {
            b15Var = null;
        }
        if (b15Var != null) {
            return b15Var.g();
        }
        if (Build.VERSION.SDK_INT < 31 || (kr3Var = this.d) == null) {
            return 1;
        }
        int i = this.e;
        if (!kr3Var.a || kr3Var.k == 0) {
            return 1;
        }
        jr3 jr3Var = (jr3) kr3Var.j.get(0);
        return ((i == -2 || i == -4) && (ir3Var = jr3Var.c) != null) ? ir3Var.e : jr3Var.b.e;
    }

    @Override // o15
    public final int h() {
        b15 b15Var = this.h;
        if (b15Var == null) {
            b15Var = null;
        }
        if (b15Var != null) {
            return b15Var.h();
        }
        return 0;
    }

    @Override // o15
    public final boolean i() {
        return g() > 1;
    }

    public final RecordingCanvas j(int i, int i2) {
        if (this.r) {
            fce.a();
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
            fce.a();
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
