// default package

import android.R;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jx4 {
    public final vf2 a;
    public final o71 d;
    public int f;
    public f3a g;
    public un6 h;
    public final Path b = new Path();
    public final Rect c = new Rect();
    public final RectF e = new RectF();

    public jx4(vf2 vf2Var) {
        this.a = vf2Var;
        this.d = new o71(vf2Var, 0.8f, 1.4f);
    }

    public final void a(Canvas canvas, boolean z) {
        canvas.save();
        canvas.clipPath(this.b);
        f3a f3aVar = this.g;
        Rect rect = this.c;
        if (f3aVar != null) {
            f3aVar.setBounds(rect);
            this.g.draw(canvas);
        }
        un6 un6Var = this.h;
        if (z) {
            if (un6Var == null) {
                un6 un6Var2 = new un6();
                this.h = un6Var2;
                un6Var2.D = true;
            } else if (un6Var.c() || this.h.d()) {
                un6 un6Var3 = this.h;
                un6Var3.b = -1L;
                un6Var3.c = -1L;
            }
        } else if (un6Var != null && !un6Var.d() && !this.h.c()) {
            this.h.a();
        }
        canvas.restore();
        un6 un6Var4 = this.h;
        if (un6Var4 == null || un6Var4.c()) {
            return;
        }
        this.h.m(this.b);
        this.h.h(fqd.q1(0.7f, this.f), fqd.q1(1.3f, this.f), fqd.q1(1.5f, this.f), fqd.q1(2.0f, this.f));
        this.h.setBounds(rect);
        canvas.save();
        this.h.draw(canvas);
        canvas.restore();
        this.a.invalidate();
    }

    public final void b(StaticLayout[] staticLayoutArr, boolean z) {
        float M;
        int M2 = an.M(4.0f) + (((int) fqd.R2.getTextSize()) << 1);
        float max = Math.max(0, Math.min(6, pwa.U0) - 1);
        float min = Math.min(9, pwa.U0);
        float min2 = Math.min(3, pwa.U0);
        float f = -an.M(w50.B(min, 9.0f, 2.66f, 4.0f));
        float f2 = -an.M(3.0f);
        float M3 = an.M(5.0f) + M2;
        float lineWidth = staticLayoutArr[0].getLineWidth(0) + an.M(r1);
        float lineWidth2 = staticLayoutArr[1].getLineWidth(0) + an.M(r1);
        this.b.rewind();
        if (!z) {
            max = pwa.U0 / 2.0f;
        }
        float M4 = an.M(max) << 1;
        RectF rectF = this.e;
        rectF.set(f, f2, f + M4, M4 + f2);
        this.b.arcTo(rectF, 180.0f, 90.0f);
        float f3 = lineWidth - lineWidth2;
        float max2 = Math.abs(f3) < ((float) an.M(min2 + min)) ? Math.max(lineWidth, lineWidth2) : lineWidth;
        if (Math.abs(f3) > an.M(r14)) {
            float M5 = an.M(min2) << 1;
            if (lineWidth < lineWidth2) {
                float z2 = jl4.z(M3, f2, 0.45f, f2);
                M = an.M(min) << 1;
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
                float z3 = jl4.z(M3, f2, 0.55f, f2);
                float f5 = z3 - f2;
                rectF.set(max2 - f5, f2, max2, z3);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                M = an.M(min) << 1;
                rectF.set(lineWidth - f5, f2, lineWidth, z3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
                rectF.set(lineWidth2, z3, lineWidth2 + M5, M5 + z3);
                this.b.arcTo(rectF, 270.0f, -90.0f);
                rectF.set(lineWidth2 - M, M3 - M, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            }
        } else {
            M = an.M(min) << 1;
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
            f3a f3aVar = this.g;
            if (f3aVar == null) {
                this.g = fqd.d0(i, 2, -1);
            } else {
                fqd.G1(f3aVar, i, true);
            }
            this.g.setCallback(this.a);
            this.f = i;
        }
    }

    public final void d(boolean z) {
        f3a f3aVar;
        Rect rect = this.c;
        float centerX = rect.centerX();
        float centerY = rect.centerY();
        this.d.c(z);
        if (z && (f3aVar = this.g) != null) {
            f3aVar.setHotspot(centerX, centerY);
        }
        f3a f3aVar2 = this.g;
        if (f3aVar2 != null) {
            f3aVar2.setState(z ? new int[]{R.attr.state_enabled, R.attr.state_pressed} : new int[0]);
        }
        this.a.invalidate();
    }
}
