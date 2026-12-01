// default package

import android.R;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sq4 {
    public final yc2 a;
    public final h51 d;
    public int f;
    public rf0 g;
    public be6 h;
    public final Path b = new Path();
    public final Rect c = new Rect();
    public final RectF e = new RectF();

    public sq4(yc2 yc2Var) {
        this.a = yc2Var;
        this.d = new h51(yc2Var, 0.8f, 1.4f);
    }

    public final void a(Canvas canvas, boolean z) {
        canvas.save();
        canvas.clipPath(this.b);
        rf0 rf0Var = this.g;
        Rect rect = this.c;
        if (rf0Var != null) {
            rf0Var.setBounds(rect);
            this.g.draw(canvas);
        }
        be6 be6Var = this.h;
        if (z) {
            if (be6Var == null) {
                be6 be6Var2 = new be6();
                this.h = be6Var2;
                be6Var2.D = true;
            } else if (be6Var.c() || this.h.d()) {
                be6 be6Var3 = this.h;
                be6Var3.b = -1L;
                be6Var3.c = -1L;
            }
        } else if (be6Var != null && !be6Var.d() && !this.h.c()) {
            this.h.a();
        }
        canvas.restore();
        be6 be6Var4 = this.h;
        if (be6Var4 == null || be6Var4.c()) {
            return;
        }
        this.h.l(this.b);
        this.h.g(ctb.p1(0.7f, this.f), ctb.p1(1.3f, this.f), ctb.p1(1.5f, this.f), ctb.p1(2.0f, this.f));
        this.h.setBounds(rect);
        canvas.save();
        this.h.draw(canvas);
        canvas.restore();
        this.a.invalidate();
    }

    public final void b(StaticLayout[] staticLayoutArr, boolean z) {
        float M;
        int M2 = gl.M(4.0f) + (((int) ctb.X2.getTextSize()) << 1);
        float max = Math.max(0, Math.min(6, vja.U0) - 1);
        float min = Math.min(9, vja.U0);
        float min2 = Math.min(3, vja.U0);
        float f = -gl.M(m00.B(min, 9.0f, 2.66f, 4.0f));
        float f2 = -gl.M(3.0f);
        float M3 = gl.M(5.0f) + M2;
        float lineWidth = staticLayoutArr[0].getLineWidth(0) + gl.M(r1);
        float lineWidth2 = staticLayoutArr[1].getLineWidth(0) + gl.M(r1);
        this.b.rewind();
        if (!z) {
            max = vja.U0 / 2.0f;
        }
        float M4 = gl.M(max) << 1;
        RectF rectF = this.e;
        rectF.set(f, f2, f + M4, M4 + f2);
        this.b.arcTo(rectF, 180.0f, 90.0f);
        float f3 = lineWidth - lineWidth2;
        float max2 = Math.abs(f3) < ((float) gl.M(min2 + min)) ? Math.max(lineWidth, lineWidth2) : lineWidth;
        if (Math.abs(f3) > gl.M(r14)) {
            float M5 = gl.M(min2) << 1;
            if (lineWidth < lineWidth2) {
                float A = of4.A(M3, f2, 0.45f, f2);
                M = gl.M(min) << 1;
                rectF.set(max2 - M, f2, max2, f2 + M);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                rectF.set(lineWidth, A - M5, M5 + lineWidth, A);
                this.b.arcTo(rectF, 180.0f, -90.0f);
                float f4 = lineWidth2 - (M3 - A);
                rectF.set(f4, A, lineWidth2, M3);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                rectF.set(f4, A, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            } else {
                float A2 = of4.A(M3, f2, 0.55f, f2);
                float f5 = A2 - f2;
                rectF.set(max2 - f5, f2, max2, A2);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                M = gl.M(min) << 1;
                rectF.set(lineWidth - f5, f2, lineWidth, A2);
                this.b.arcTo(rectF, 0.0f, 90.0f);
                rectF.set(lineWidth2, A2, lineWidth2 + M5, M5 + A2);
                this.b.arcTo(rectF, 270.0f, -90.0f);
                rectF.set(lineWidth2 - M, M3 - M, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            }
        } else {
            M = gl.M(min) << 1;
            float f6 = max2 - M;
            rectF.set(f6, f2, max2, f2 + M);
            this.b.arcTo(rectF, 270.0f, 90.0f);
            rectF.set(f6, M3 - M, max2, M3);
            this.b.arcTo(rectF, 0.0f, 90.0f);
        }
        rectF.set(f, M3 - M, M + f, M3);
        this.b.arcTo(rectF, 90.0f, 90.0f);
        this.b.close();
        this.c.set((int) f, (int) f2, (int) Math.max(lineWidth, lineWidth2), (int) M3);
    }

    public final void c(int i) {
        if (this.f != i) {
            rf0 rf0Var = this.g;
            if (rf0Var == null) {
                this.g = ctb.f0(i, 2, -1);
            } else {
                ctb.F1(rf0Var, i, true);
            }
            this.g.setCallback(this.a);
            this.f = i;
        }
    }

    public final void d(boolean z) {
        rf0 rf0Var;
        Rect rect = this.c;
        float centerX = rect.centerX();
        float centerY = rect.centerY();
        this.d.c(z);
        if (z && (rf0Var = this.g) != null) {
            rf0Var.setHotspot(centerX, centerY);
        }
        rf0 rf0Var2 = this.g;
        if (rf0Var2 != null) {
            rf0Var2.setState(z ? new int[]{R.attr.state_enabled, R.attr.state_pressed} : new int[0]);
        }
        this.a.invalidate();
    }
}
