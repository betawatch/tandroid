// default package

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class b35 implements w25, hm0, f25 {
    public final w25 a;
    public qf9 c;
    public us3 d;
    public int e;
    public w25 f;
    public r15 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final be9 w = new be9(0, false);
    public final RenderNode b = wl1.k();

    public b35(w25 w25Var) {
        this.a = w25Var;
    }

    @Override // f25
    public final int a() {
        r15 r15Var = this.h;
        if (r15Var == null) {
            r15Var = null;
        }
        if (r15Var != null) {
            return r15Var.a();
        }
        return 0;
    }

    @Override // hm0
    public final gm0 b() {
        gm0 gm0Var = new gm0(this, this, this);
        c(gm0Var);
        return gm0Var;
    }

    @Override // hm0
    public final void c(gm0 gm0Var) {
        this.w.add(gm0Var);
    }

    @Override // f25
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        us3 us3Var;
        r15 r15Var = this.h;
        if (r15Var == null) {
            r15Var = null;
        }
        if (this.f != null || r15Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            w25 w25Var = this.f;
            if (w25Var != null) {
                float f4 = i << 1;
                w25Var.e(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (r15Var == null && Build.VERSION.SDK_INT >= 31 && (us3Var = this.d) != null) {
                us3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (r15Var != null) {
            r15Var.d(f, f2, i, canvas, rectF);
        }
    }

    @Override // w25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            w25 w25Var = this.a;
            if (w25Var != null) {
                w25Var.e(f, f2, f3, f4, canvas);
                return;
            }
            return;
        }
        if (this.r) {
            knb.c();
            return;
        }
        w25 w25Var2 = this.f;
        if (w25Var2 != null) {
            w25Var2.e(f, f2, f3, f4, canvas);
        }
        canvas.save();
        if (!this.n) {
            canvas.clipRect(f, f2, f3, f4);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            r15 r15Var = this.h;
            if (r15Var != null) {
                r15Var.e(f, f2, f3, f4, canvas);
            } else {
                us3 us3Var = this.d;
                if (us3Var != null) {
                    us3Var.c(canvas, this.e);
                }
            }
            canvas.restore();
        }
        canvas.drawRenderNode(this.b);
        canvas.restore();
    }

    @Override // f25
    public final int f() {
        us3 us3Var;
        ss3 ss3Var;
        r15 r15Var = this.h;
        if (r15Var == null) {
            r15Var = null;
        }
        if (r15Var != null) {
            return r15Var.f();
        }
        if (Build.VERSION.SDK_INT < 31 || (us3Var = this.d) == null) {
            return 1;
        }
        int i = this.e;
        if (!us3Var.a || us3Var.k == 0) {
            return 1;
        }
        ts3 ts3Var = (ts3) us3Var.j.get(0);
        return ((i == -2 || i == -4) && (ss3Var = ts3Var.c) != null) ? ss3Var.e : ts3Var.b.e;
    }

    @Override // f25
    public final int g() {
        r15 r15Var = this.h;
        if (r15Var == null) {
            r15Var = null;
        }
        if (r15Var != null) {
            return r15Var.g();
        }
        return 0;
    }

    @Override // f25
    public final boolean h() {
        return f() > 1;
    }

    public final RecordingCanvas i(int i, int i2) {
        if (this.r) {
            knb.c();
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
            knb.c();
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
