// default package

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class p55 implements g55, sm0, p45 {
    public final g55 a;
    public ij9 c;
    public tt3 d;
    public int e;
    public g55 f;
    public c45 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final th9 w = new th9(0, false);
    public final RenderNode b = iw1.k();

    public p55(g55 g55Var) {
        this.a = g55Var;
    }

    @Override // g55
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            g55 g55Var = this.a;
            if (g55Var != null) {
                g55Var.J(f, f2, f3, f4, canvas);
                return;
            }
            return;
        }
        if (this.r) {
            vrb.a();
            return;
        }
        g55 g55Var2 = this.f;
        if (g55Var2 != null) {
            g55Var2.J(f, f2, f3, f4, canvas);
        }
        canvas.save();
        if (!this.n) {
            canvas.clipRect(f, f2, f3, f4);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            c45 c45Var = this.h;
            if (c45Var != null) {
                c45Var.J(f, f2, f3, f4, canvas);
            } else {
                tt3 tt3Var = this.d;
                if (tt3Var != null) {
                    tt3Var.c(canvas, this.e);
                }
            }
            canvas.restore();
        }
        canvas.drawRenderNode(this.b);
        canvas.restore();
    }

    @Override // p45
    public final int a() {
        c45 c45Var = this.h;
        if (c45Var == null) {
            c45Var = null;
        }
        if (c45Var != null) {
            return c45Var.a();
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

    @Override // p45
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        tt3 tt3Var;
        c45 c45Var = this.h;
        if (c45Var == null) {
            c45Var = null;
        }
        if (this.f != null || c45Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            g55 g55Var = this.f;
            if (g55Var != null) {
                float f4 = i << 1;
                g55Var.J(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (c45Var == null && Build.VERSION.SDK_INT >= 31 && (tt3Var = this.d) != null) {
                tt3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (c45Var != null) {
            c45Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override // p45
    public final int e() {
        tt3 tt3Var;
        rt3 rt3Var;
        c45 c45Var = this.h;
        if (c45Var == null) {
            c45Var = null;
        }
        if (c45Var != null) {
            return c45Var.e();
        }
        if (Build.VERSION.SDK_INT < 31 || (tt3Var = this.d) == null) {
            return 1;
        }
        int i = this.e;
        if (!tt3Var.a || tt3Var.k == 0) {
            return 1;
        }
        st3 st3Var = (st3) tt3Var.j.get(0);
        return ((i == -2 || i == -4) && (rt3Var = st3Var.c) != null) ? rt3Var.e : st3Var.b.e;
    }

    @Override // p45
    public final int f() {
        c45 c45Var = this.h;
        if (c45Var == null) {
            c45Var = null;
        }
        if (c45Var != null) {
            return c45Var.f();
        }
        return 0;
    }

    @Override // p45
    public final boolean g() {
        return e() > 1;
    }

    public final RecordingCanvas h(int i, int i2) {
        if (this.r) {
            vrb.a();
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
            vrb.a();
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
