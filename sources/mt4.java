// default package

import android.R;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mt4 {
    public final pd2 a;
    public final m61 d;
    public int f;
    public qw9 g;
    public uh6 h;
    public final Path b = new Path();
    public final Rect c = new Rect();
    public final RectF e = new RectF();

    public mt4(pd2 pd2Var) {
        this.a = pd2Var;
        this.d = new m61(pd2Var, 0.8f, 1.4f);
    }

    public final void a(Canvas canvas, boolean z) {
        canvas.save();
        canvas.clipPath(this.b);
        qw9 qw9Var = this.g;
        Rect rect = this.c;
        if (qw9Var != null) {
            qw9Var.setBounds(rect);
            this.g.draw(canvas);
        }
        uh6 uh6Var = this.h;
        if (z) {
            if (uh6Var == null) {
                uh6 uh6Var2 = new uh6();
                this.h = uh6Var2;
                uh6Var2.D = true;
            } else if (uh6Var.c() || this.h.d()) {
                uh6 uh6Var3 = this.h;
                uh6Var3.b = -1L;
                uh6Var3.c = -1L;
            }
        } else if (uh6Var != null && !uh6Var.d() && !this.h.c()) {
            this.h.a();
        }
        canvas.restore();
        uh6 uh6Var4 = this.h;
        if (uh6Var4 == null || uh6Var4.c()) {
            return;
        }
        this.h.l(this.b);
        this.h.g(yle.q1(0.7f, this.f), yle.q1(1.3f, this.f), yle.q1(1.5f, this.f), yle.q1(2.0f, this.f));
        this.h.setBounds(rect);
        canvas.save();
        this.h.draw(canvas);
        canvas.restore();
        this.a.invalidate();
    }

    public final void b(StaticLayout[] staticLayoutArr, boolean z) {
        float M;
        int M2 = nm.M(4.0f) + (((int) yle.R2.getTextSize()) << 1);
        float max = Math.max(0, Math.min(6, apa.U0) - 1);
        float min = Math.min(9, apa.U0);
        float min2 = Math.min(3, apa.U0);
        float f = -nm.M(h50.B(min, 9.0f, 2.66f, 4.0f));
        float f2 = -nm.M(3.0f);
        float M3 = nm.M(5.0f) + M2;
        float lineWidth = staticLayoutArr[0].getLineWidth(0) + nm.M(r1);
        float lineWidth2 = staticLayoutArr[1].getLineWidth(0) + nm.M(r1);
        this.b.rewind();
        if (!z) {
            max = apa.U0 / 2.0f;
        }
        float M4 = nm.M(max) << 1;
        RectF rectF = this.e;
        rectF.set(f, f2, f + M4, M4 + f2);
        this.b.arcTo(rectF, 180.0f, 90.0f);
        float f3 = lineWidth - lineWidth2;
        float max2 = Math.abs(f3) < ((float) nm.M(min2 + min)) ? Math.max(lineWidth, lineWidth2) : lineWidth;
        if (Math.abs(f3) > nm.M(r14)) {
            float M5 = nm.M(min2) << 1;
            if (lineWidth < lineWidth2) {
                float z2 = sh4.z(M3, f2, 0.45f, f2);
                M = nm.M(min) << 1;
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
                float z3 = sh4.z(M3, f2, 0.55f, f2);
                float f5 = z3 - f2;
                rectF.set(max2 - f5, f2, max2, z3);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                M = nm.M(min) << 1;
                rectF.set(lineWidth - f5, f2, lineWidth, z3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
                rectF.set(lineWidth2, z3, lineWidth2 + M5, M5 + z3);
                this.b.arcTo(rectF, 270.0f, -90.0f);
                rectF.set(lineWidth2 - M, M3 - M, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            }
        } else {
            M = nm.M(min) << 1;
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
            qw9 qw9Var = this.g;
            if (qw9Var == null) {
                this.g = yle.d0(i, 2, -1);
            } else {
                yle.G1(qw9Var, i, true);
            }
            this.g.setCallback(this.a);
            this.f = i;
        }
    }

    public final void d(boolean z) {
        qw9 qw9Var;
        Rect rect = this.c;
        float centerX = rect.centerX();
        float centerY = rect.centerY();
        this.d.c(z);
        if (z && (qw9Var = this.g) != null) {
            qw9Var.setHotspot(centerX, centerY);
        }
        qw9 qw9Var2 = this.g;
        if (qw9Var2 != null) {
            qw9Var2.setState(z ? new int[]{R.attr.state_enabled, R.attr.state_pressed} : new int[0]);
        }
        this.a.invalidate();
    }
}
