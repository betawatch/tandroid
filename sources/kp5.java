// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kp5 {
    public float a;
    public float b;
    public float c;
    public boolean e;
    public final dxf f;
    public final dxf g;
    public ValueAnimator j;
    public int k;
    public float d = 0.0f;
    public boolean h = false;
    public float i = 1.0f;

    public kp5(int i, int i2, int i3, int i4) {
        dxf dxfVar = new dxf(i4 - 1);
        this.f = dxfVar;
        dxf dxfVar2 = new dxf(i4);
        this.g = dxfVar2;
        dxfVar.a = i;
        dxfVar.b = i2;
        dxfVar2.a = i - i3;
        dxfVar2.b = i2 - i3;
        dxfVar.b();
        dxfVar2.b();
        dxfVar.d.setColor(-1);
        dxfVar.d.setAlpha(20);
        dxfVar2.d.setColor(-1);
        dxfVar2.d.setAlpha(36);
    }

    public final void a(float f, float f2, Canvas canvas, View view) {
        dxf dxfVar = this.f;
        Paint paint = dxfVar.d;
        float f3 = (this.a * 0.4f) + 0.8f;
        if (this.e || this.d != 0.0f) {
            canvas.save();
            float interpolation = q33.f.getInterpolation(this.d) * f3;
            canvas.scale(interpolation, interpolation, f, f2);
            dxfVar.g(this.a, this.i);
            dxfVar.a(f, f2, canvas, paint);
            float f4 = this.a;
            float f5 = this.i;
            dxf dxfVar2 = this.g;
            dxfVar2.g(f4, f5);
            dxfVar2.a(f, f2, canvas, paint);
            canvas.restore();
        }
        if (this.h && this.k == 0) {
            return;
        }
        int i = this.k;
        if (i != 0) {
            this.k = i - 1;
        }
        if (this.d != 0.0f) {
            view.invalidate();
        }
    }

    public final void b(double d) {
        float f = ((float) d) / 80.0f;
        float f2 = 0.0f;
        if (!this.e) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f2 = 1.0f;
        } else if (f >= 0.0f) {
            f2 = f;
        }
        this.b = f2;
        this.c = (f2 - this.a) / 200.0f;
    }

    public final void c() {
        float f = this.b;
        float f2 = this.a;
        if (f != f2) {
            float f3 = this.c;
            float f4 = (16.0f * f3) + f2;
            this.a = f4;
            if (f3 > 0.0f) {
                if (f4 > f) {
                    this.a = f;
                }
            } else if (f4 < f) {
                this.a = f;
            }
        }
        boolean z = this.e;
        if (z) {
            float f5 = this.d;
            if (f5 != 1.0f) {
                float f6 = f5 + 0.045714285f;
                this.d = f6;
                if (f6 > 1.0f) {
                    this.d = 1.0f;
                    return;
                }
                return;
            }
        }
        if (z) {
            return;
        }
        float f7 = this.d;
        if (f7 != 0.0f) {
            float f8 = f7 - 0.045714285f;
            this.d = f8;
            if (f8 < 0.0f) {
                this.d = 0.0f;
            }
        }
    }
}
