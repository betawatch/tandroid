// default package

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class j15 implements e15, kl0, o05 {
    public final e15 a;
    public vd9 c;
    public gr3 d;
    public int e;
    public e15 f;
    public a05 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final gc9 w = new gc9(0, false);
    public final RenderNode b = xk1.k();

    public j15(e15 e15Var) {
        this.a = e15Var;
    }

    @Override // o05
    public final int a() {
        a05 a05Var = this.h;
        if (a05Var == null) {
            a05Var = null;
        }
        if (a05Var != null) {
            return a05Var.a();
        }
        return 0;
    }

    @Override // kl0
    public final jl0 b() {
        jl0 jl0Var = new jl0(this, this, this);
        c(jl0Var);
        return jl0Var;
    }

    @Override // kl0
    public final void c(jl0 jl0Var) {
        this.w.add(jl0Var);
    }

    @Override // o05
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        gr3 gr3Var;
        a05 a05Var = this.h;
        if (a05Var == null) {
            a05Var = null;
        }
        if (this.f != null || a05Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            e15 e15Var = this.f;
            if (e15Var != null) {
                float f4 = i << 1;
                e15Var.e(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (a05Var == null && Build.VERSION.SDK_INT >= 31 && (gr3Var = this.d) != null) {
                gr3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (a05Var != null) {
            a05Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override // e15
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            e15 e15Var = this.a;
            if (e15Var != null) {
                e15Var.e(f, f2, f3, f4, canvas);
                return;
            }
            return;
        }
        if (this.r) {
            llb.c();
            return;
        }
        e15 e15Var2 = this.f;
        if (e15Var2 != null) {
            e15Var2.e(f, f2, f3, f4, canvas);
        }
        canvas.save();
        if (!this.n) {
            canvas.clipRect(f, f2, f3, f4);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            a05 a05Var = this.h;
            if (a05Var != null) {
                a05Var.e(f, f2, f3, f4, canvas);
            } else {
                gr3 gr3Var = this.d;
                if (gr3Var != null) {
                    gr3Var.c(canvas, this.e);
                }
            }
            canvas.restore();
        }
        canvas.drawRenderNode(this.b);
        canvas.restore();
    }

    @Override // o05
    public final int f() {
        gr3 gr3Var;
        er3 er3Var;
        a05 a05Var = this.h;
        if (a05Var == null) {
            a05Var = null;
        }
        if (a05Var != null) {
            return a05Var.f();
        }
        if (Build.VERSION.SDK_INT < 31 || (gr3Var = this.d) == null) {
            return 1;
        }
        int i = this.e;
        if (!gr3Var.a || gr3Var.k == 0) {
            return 1;
        }
        fr3 fr3Var = (fr3) gr3Var.j.get(0);
        return ((i == -2 || i == -4) && (er3Var = fr3Var.c) != null) ? er3Var.e : fr3Var.b.e;
    }

    @Override // o05
    public final int g() {
        a05 a05Var = this.h;
        if (a05Var == null) {
            a05Var = null;
        }
        if (a05Var != null) {
            return a05Var.g();
        }
        return 0;
    }

    @Override // o05
    public final boolean h() {
        return f() > 1;
    }

    public final RecordingCanvas i(int i, int i2) {
        if (this.r) {
            llb.c();
            return null;
        }
        this.r = true;
        this.b.setPosition(0, 0, i, i2);
        RecordingCanvas beginRecording = this.b.beginRecording(i, i2);
        this.s = beginRecording;
        return beginRecording;
    }

    public final void j() {
        if (!this.r) {
            llb.c();
            return;
        }
        this.b.endRecording();
        this.r = false;
        this.s = null;
    }

    public final boolean k(int i, int i2) {
        return (this.b.hasDisplayList() && this.b.getWidth() == i && this.b.getHeight() == i2) ? false : true;
    }

    public final void l(float f) {
        this.b.setRenderEffect(f > 0.0f ? RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP) : null);
    }

    public final void m(float f, RenderEffect renderEffect) {
        this.b.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP), renderEffect));
    }

    public final void n(int i, int i2) {
        this.b.setPosition(0, 0, i, i2);
    }
}
