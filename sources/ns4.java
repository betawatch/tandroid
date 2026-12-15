// default package

import android.R;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ns4 {
    public final yd2 a;
    public final e61 d;
    public int f;
    public tv9 g;
    public lh6 h;
    public final Path b = new Path();
    public final Rect c = new Rect();
    public final RectF e = new RectF();

    public ns4(yd2 yd2Var) {
        this.a = yd2Var;
        this.d = new e61(yd2Var, 0.8f, 1.4f);
    }

    public final void a(Canvas canvas, boolean z) {
        canvas.save();
        canvas.clipPath(this.b);
        tv9 tv9Var = this.g;
        Rect rect = this.c;
        if (tv9Var != null) {
            tv9Var.setBounds(rect);
            this.g.draw(canvas);
        }
        lh6 lh6Var = this.h;
        if (z) {
            if (lh6Var == null) {
                lh6 lh6Var2 = new lh6();
                this.h = lh6Var2;
                lh6Var2.D = true;
            } else if (lh6Var.c() || this.h.d()) {
                lh6 lh6Var3 = this.h;
                lh6Var3.b = -1L;
                lh6Var3.c = -1L;
            }
        } else if (lh6Var != null && !lh6Var.d() && !this.h.c()) {
            this.h.a();
        }
        canvas.restore();
        lh6 lh6Var4 = this.h;
        if (lh6Var4 == null || lh6Var4.c()) {
            return;
        }
        this.h.m(this.b);
        this.h.h(vxb.p1(0.7f, this.f), vxb.p1(1.3f, this.f), vxb.p1(1.5f, this.f), vxb.p1(2.0f, this.f));
        this.h.setBounds(rect);
        canvas.save();
        this.h.draw(canvas);
        canvas.restore();
        this.a.invalidate();
    }

    public final void b(StaticLayout[] staticLayoutArr, boolean z) {
        float M;
        int M2 = bm.M(4.0f) + (((int) vxb.R2.getTextSize()) << 1);
        float max = Math.max(0, Math.min(6, doa.U0) - 1);
        float min = Math.min(9, doa.U0);
        float min2 = Math.min(3, doa.U0);
        float f = -bm.M(o40.B(min, 9.0f, 2.66f, 4.0f));
        float f2 = -bm.M(3.0f);
        float M3 = bm.M(5.0f) + M2;
        float lineWidth = staticLayoutArr[0].getLineWidth(0) + bm.M(r1);
        float lineWidth2 = staticLayoutArr[1].getLineWidth(0) + bm.M(r1);
        this.b.rewind();
        if (!z) {
            max = doa.U0 / 2.0f;
        }
        float M4 = bm.M(max) << 1;
        RectF rectF = this.e;
        rectF.set(f, f2, f + M4, M4 + f2);
        this.b.arcTo(rectF, 180.0f, 90.0f);
        float f3 = lineWidth - lineWidth2;
        float max2 = Math.abs(f3) < ((float) bm.M(min2 + min)) ? Math.max(lineWidth, lineWidth2) : lineWidth;
        if (Math.abs(f3) > bm.M(r14)) {
            float M5 = bm.M(min2) << 1;
            if (lineWidth < lineWidth2) {
                float z2 = go4.z(M3, f2, 0.45f, f2);
                M = bm.M(min) << 1;
                rectF.set(max2 - M, f2, max2, f2 + M);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                rectF.set(lineWidth, z2 - M5, M5 + lineWidth, z2);
                this.b.arcTo(rectF, 180.0f, -90.0f);
                float f4 = lineWidth2 - (M3 - z2);
                rectF.set(f4, z2, lineWidth2, M3);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                rectF.set(f4, z2, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            } else {
                float z3 = go4.z(M3, f2, 0.55f, f2);
                float f5 = z3 - f2;
                rectF.set(max2 - f5, f2, max2, z3);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                M = bm.M(min) << 1;
                rectF.set(lineWidth - f5, f2, lineWidth, z3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
                rectF.set(lineWidth2, z3, lineWidth2 + M5, M5 + z3);
                this.b.arcTo(rectF, 270.0f, -90.0f);
                rectF.set(lineWidth2 - M, M3 - M, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            }
        } else {
            M = bm.M(min) << 1;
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
            tv9 tv9Var = this.g;
            if (tv9Var == null) {
                this.g = vxb.c0(i, 2, -1);
            } else {
                vxb.F1(tv9Var, i, true);
            }
            this.g.setCallback(this.a);
            this.f = i;
        }
    }

    public final void d(boolean z) {
        tv9 tv9Var;
        Rect rect = this.c;
        float centerX = rect.centerX();
        float centerY = rect.centerY();
        this.d.c(z);
        if (z && (tv9Var = this.g) != null) {
            tv9Var.setHotspot(centerX, centerY);
        }
        tv9 tv9Var2 = this.g;
        if (tv9Var2 != null) {
            tv9Var2.setState(z ? new int[]{R.attr.state_enabled, R.attr.state_pressed} : new int[0]);
        }
        this.a.invalidate();
    }
}
