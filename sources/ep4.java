// default package

import android.R;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ep4 {
    public final nb2 a;
    public final u51 d;
    public int f;
    public km9 g;
    public ec6 h;
    public final Path b = new Path();
    public final Rect c = new Rect();
    public final RectF e = new RectF();

    public ep4(nb2 nb2Var) {
        this.a = nb2Var;
        this.d = new u51(nb2Var, 0.8f, 1.4f);
    }

    public final void a(Canvas canvas, boolean z) {
        canvas.save();
        canvas.clipPath(this.b);
        km9 km9Var = this.g;
        Rect rect = this.c;
        if (km9Var != null) {
            km9Var.setBounds(rect);
            this.g.draw(canvas);
        }
        ec6 ec6Var = this.h;
        if (z) {
            if (ec6Var == null) {
                ec6 ec6Var2 = new ec6();
                this.h = ec6Var2;
                ec6Var2.D = true;
            } else if (ec6Var.c() || this.h.d()) {
                ec6 ec6Var3 = this.h;
                ec6Var3.b = -1L;
                ec6Var3.c = -1L;
            }
        } else if (ec6Var != null && !ec6Var.d() && !this.h.c()) {
            this.h.a();
        }
        canvas.restore();
        ec6 ec6Var4 = this.h;
        if (ec6Var4 == null || ec6Var4.c()) {
            return;
        }
        this.h.l(this.b);
        this.h.g(eve.q1(0.7f, this.f), eve.q1(1.3f, this.f), eve.q1(1.5f, this.f), eve.q1(2.0f, this.f));
        this.h.setBounds(rect);
        canvas.save();
        this.h.draw(canvas);
        canvas.restore();
        this.a.invalidate();
    }

    public final void b(StaticLayout[] staticLayoutArr, boolean z) {
        float M;
        int M2 = pm.M(4.0f) + (((int) eve.R2.getTextSize()) << 1);
        float max = Math.max(0, Math.min(6, yda.U0) - 1);
        float min = Math.min(9, yda.U0);
        float min2 = Math.min(3, yda.U0);
        float f = -pm.M(b50.B(min, 9.0f, 2.66f, 4.0f));
        float f2 = -pm.M(3.0f);
        float M3 = pm.M(5.0f) + M2;
        float lineWidth = staticLayoutArr[0].getLineWidth(0) + pm.M(r1);
        float lineWidth2 = staticLayoutArr[1].getLineWidth(0) + pm.M(r1);
        this.b.rewind();
        if (!z) {
            max = yda.U0 / 2.0f;
        }
        float M4 = pm.M(max) << 1;
        RectF rectF = this.e;
        rectF.set(f, f2, f + M4, M4 + f2);
        this.b.arcTo(rectF, 180.0f, 90.0f);
        float f3 = lineWidth - lineWidth2;
        float max2 = Math.abs(f3) < ((float) pm.M(min2 + min)) ? Math.max(lineWidth, lineWidth2) : lineWidth;
        if (Math.abs(f3) > pm.M(r14)) {
            float M5 = pm.M(min2) << 1;
            if (lineWidth < lineWidth2) {
                float A = vd4.A(M3, f2, 0.45f, f2);
                M = pm.M(min) << 1;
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
                float A2 = vd4.A(M3, f2, 0.55f, f2);
                float f5 = A2 - f2;
                rectF.set(max2 - f5, f2, max2, A2);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                M = pm.M(min) << 1;
                rectF.set(lineWidth - f5, f2, lineWidth, A2);
                this.b.arcTo(rectF, 0.0f, 90.0f);
                rectF.set(lineWidth2, A2, lineWidth2 + M5, M5 + A2);
                this.b.arcTo(rectF, 270.0f, -90.0f);
                rectF.set(lineWidth2 - M, M3 - M, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            }
        } else {
            M = pm.M(min) << 1;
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
            km9 km9Var = this.g;
            if (km9Var == null) {
                this.g = eve.d0(i, 2, -1);
            } else {
                eve.G1(km9Var, i, true);
            }
            this.g.setCallback(this.a);
            this.f = i;
        }
    }

    public final void d(boolean z) {
        km9 km9Var;
        Rect rect = this.c;
        float centerX = rect.centerX();
        float centerY = rect.centerY();
        this.d.c(z);
        if (z && (km9Var = this.g) != null) {
            km9Var.setHotspot(centerX, centerY);
        }
        km9 km9Var2 = this.g;
        if (km9Var2 != null) {
            km9Var2.setState(z ? new int[]{R.attr.state_enabled, R.attr.state_pressed} : new int[0]);
        }
        this.a.invalidate();
    }
}
