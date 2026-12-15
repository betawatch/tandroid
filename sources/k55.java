// default package

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class k55 implements b55, sm0, k45 {
    public final b55 a;
    public cj9 c;
    public qt3 d;
    public int e;
    public b55 f;
    public x35 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final nh9 w = new nh9(0, false);
    public final RenderNode b = iw1.k();

    public k55(b55 b55Var) {
        this.a = b55Var;
    }

    @Override // b55
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            b55 b55Var = this.a;
            if (b55Var != null) {
                b55Var.J(f, f2, f3, f4, canvas);
                return;
            }
            return;
        }
        if (this.r) {
            irb.a();
            return;
        }
        b55 b55Var2 = this.f;
        if (b55Var2 != null) {
            b55Var2.J(f, f2, f3, f4, canvas);
        }
        canvas.save();
        if (!this.n) {
            canvas.clipRect(f, f2, f3, f4);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            x35 x35Var = this.h;
            if (x35Var != null) {
                x35Var.J(f, f2, f3, f4, canvas);
            } else {
                qt3 qt3Var = this.d;
                if (qt3Var != null) {
                    qt3Var.c(canvas, this.e);
                }
            }
            canvas.restore();
        }
        canvas.drawRenderNode(this.b);
        canvas.restore();
    }

    @Override // k45
    public final int a() {
        x35 x35Var = this.h;
        if (x35Var == null) {
            x35Var = null;
        }
        if (x35Var != null) {
            return x35Var.a();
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

    @Override // k45
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        qt3 qt3Var;
        x35 x35Var = this.h;
        if (x35Var == null) {
            x35Var = null;
        }
        if (this.f != null || x35Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            b55 b55Var = this.f;
            if (b55Var != null) {
                float f4 = i << 1;
                b55Var.J(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (x35Var == null && Build.VERSION.SDK_INT >= 31 && (qt3Var = this.d) != null) {
                qt3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (x35Var != null) {
            x35Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override // k45
    public final int e() {
        qt3 qt3Var;
        ot3 ot3Var;
        x35 x35Var = this.h;
        if (x35Var == null) {
            x35Var = null;
        }
        if (x35Var != null) {
            return x35Var.e();
        }
        if (Build.VERSION.SDK_INT < 31 || (qt3Var = this.d) == null) {
            return 1;
        }
        int i = this.e;
        if (!qt3Var.a || qt3Var.k == 0) {
            return 1;
        }
        pt3 pt3Var = (pt3) qt3Var.j.get(0);
        return ((i == -2 || i == -4) && (ot3Var = pt3Var.c) != null) ? ot3Var.e : pt3Var.b.e;
    }

    @Override // k45
    public final int f() {
        x35 x35Var = this.h;
        if (x35Var == null) {
            x35Var = null;
        }
        if (x35Var != null) {
            return x35Var.f();
        }
        return 0;
    }

    @Override // k45
    public final boolean g() {
        return e() > 1;
    }

    public final RecordingCanvas h(int i, int i2) {
        if (this.r) {
            irb.a();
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
            irb.a();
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
