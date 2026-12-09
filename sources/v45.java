// default package

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class v45 implements q45, rm0, z35 {
    public final q45 a;
    public ji9 c;
    public et3 d;
    public int e;
    public q45 f;
    public l35 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final ug9 w = new ug9(0, false);
    public final RenderNode b = hm1.k();

    public v45(q45 q45Var) {
        this.a = q45Var;
    }

    @Override // q45
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            q45 q45Var = this.a;
            if (q45Var != null) {
                q45Var.J(f, f2, f3, f4, canvas);
                return;
            }
            return;
        }
        if (this.r) {
            bqb.b();
            return;
        }
        q45 q45Var2 = this.f;
        if (q45Var2 != null) {
            q45Var2.J(f, f2, f3, f4, canvas);
        }
        canvas.save();
        if (!this.n) {
            canvas.clipRect(f, f2, f3, f4);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            l35 l35Var = this.h;
            if (l35Var != null) {
                l35Var.J(f, f2, f3, f4, canvas);
            } else {
                et3 et3Var = this.d;
                if (et3Var != null) {
                    et3Var.c(canvas, this.e);
                }
            }
            canvas.restore();
        }
        canvas.drawRenderNode(this.b);
        canvas.restore();
    }

    @Override // z35
    public final int a() {
        l35 l35Var = this.h;
        if (l35Var == null) {
            l35Var = null;
        }
        if (l35Var != null) {
            return l35Var.a();
        }
        return 0;
    }

    @Override // rm0
    public final qm0 b() {
        qm0 qm0Var = new qm0(this, this, this);
        c(qm0Var);
        return qm0Var;
    }

    @Override // rm0
    public final void c(qm0 qm0Var) {
        this.w.add(qm0Var);
    }

    @Override // z35
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        et3 et3Var;
        l35 l35Var = this.h;
        if (l35Var == null) {
            l35Var = null;
        }
        if (this.f != null || l35Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            q45 q45Var = this.f;
            if (q45Var != null) {
                float f4 = i << 1;
                q45Var.J(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (l35Var == null && Build.VERSION.SDK_INT >= 31 && (et3Var = this.d) != null) {
                et3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (l35Var != null) {
            l35Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override // z35
    public final int e() {
        et3 et3Var;
        ct3 ct3Var;
        l35 l35Var = this.h;
        if (l35Var == null) {
            l35Var = null;
        }
        if (l35Var != null) {
            return l35Var.e();
        }
        if (Build.VERSION.SDK_INT < 31 || (et3Var = this.d) == null) {
            return 1;
        }
        int i = this.e;
        if (!et3Var.a || et3Var.k == 0) {
            return 1;
        }
        dt3 dt3Var = (dt3) et3Var.j.get(0);
        return ((i == -2 || i == -4) && (ct3Var = dt3Var.c) != null) ? ct3Var.e : dt3Var.b.e;
    }

    @Override // z35
    public final int f() {
        l35 l35Var = this.h;
        if (l35Var == null) {
            l35Var = null;
        }
        if (l35Var != null) {
            return l35Var.f();
        }
        return 0;
    }

    @Override // z35
    public final boolean g() {
        return e() > 1;
    }

    public final RecordingCanvas h(int i, int i2) {
        if (this.r) {
            bqb.b();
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
            bqb.b();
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
