// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class qz7 {
    public Paint a;
    public Paint b;
    public View c;
    public cr1 d;
    public long e;
    public RectF f;
    public float g;
    public float h;
    public float i;
    private Path j;
    public boolean k;
    public boolean l;

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00e3, code lost:
    
        if (r27.k != r27.l) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, int i) {
        float f;
        Paint paint = this.b;
        View view = this.c;
        RectF rectF = this.f;
        Paint paint2 = this.a;
        int M = pl.M(110.0f);
        int M2 = pl.M(mka.k1 ? 78.0f : 72.0f);
        float measuredWidth = ((view.getMeasuredWidth() + r2) * this.h) - ep9.x(62.0f, 3, M);
        int i2 = M / 2;
        paint2.setColor(wtb.w0(null, wtb.d6, false));
        int i3 = M2 / 2;
        float f2 = measuredWidth + i2;
        canvas.drawRect(0.0f, i - i3, f2, i + i3 + 1, paint2);
        paint2.setColor(-69120);
        float f3 = M + measuredWidth;
        rectF.set(measuredWidth, i - i2, f3, r14 + M);
        float f4 = this.g;
        int e = (int) (f4 < 0.5f ? ep9.e(f4, 0.5f, 1.0f, 35.0f) : ((f4 - 0.5f) * 35.0f) / 0.5f);
        float f5 = e;
        float f6 = 360 - (e << 1);
        canvas.drawArc(rectF, f5, f6, true, paint);
        canvas.drawArc(rectF, f5, f6, true, paint2);
        int i4 = -16777216;
        paint2.setColor(-16777216);
        float f7 = 8.0f;
        canvas.drawCircle(f2 - pl.M(8.0f), (M / 4) + r14, pl.M(8.0f), paint2);
        canvas.save();
        float f8 = 20.0f;
        canvas.translate(f3 + pl.M(20.0f), i - pl.M(25.0f));
        int i5 = 0;
        for (int i6 = 3; i5 < i6; i6 = 3) {
            Path path = this.j;
            float f9 = f7;
            if (path != null) {
                f = f8;
            } else {
                f = f8;
                path = new Path();
                this.j = path;
            }
            path.reset();
            boolean z = this.k;
            this.l = z;
            Path path2 = this.j;
            if (z) {
                path2.moveTo(0.0f, pl.M(50.0f));
                this.j.lineTo(0.0f, pl.M(24.0f));
                rectF.set(0.0f, 0.0f, pl.M(42.0f), pl.M(24.0f));
                this.j.arcTo(rectF, 180.0f, 180.0f, false);
                this.j.lineTo(pl.M(42.0f), pl.M(50.0f));
                this.j.lineTo(pl.M(35.0f), pl.M(43.0f));
                this.j.lineTo(pl.M(28.0f), pl.M(50.0f));
                this.j.lineTo(pl.M(21.0f), pl.M(43.0f));
                this.j.lineTo(pl.M(14.0f), pl.M(50.0f));
                this.j.lineTo(pl.M(7.0f), pl.M(43.0f));
            } else {
                path2.moveTo(0.0f, pl.M(43.0f));
                this.j.lineTo(0.0f, pl.M(24.0f));
                rectF.set(0.0f, 0.0f, pl.M(42.0f), pl.M(24.0f));
                this.j.arcTo(rectF, 180.0f, 180.0f, false);
                this.j.lineTo(pl.M(42.0f), pl.M(43.0f));
                this.j.lineTo(pl.M(35.0f), pl.M(50.0f));
                this.j.lineTo(pl.M(28.0f), pl.M(43.0f));
                this.j.lineTo(pl.M(21.0f), pl.M(50.0f));
                this.j.lineTo(pl.M(14.0f), pl.M(43.0f));
                this.j.lineTo(pl.M(7.0f), pl.M(50.0f));
            }
            this.j.close();
            canvas.drawPath(this.j, paint);
            if (i5 == 0) {
                paint2.setColor(-90112);
            } else if (i5 == 1) {
                paint2.setColor(-85326);
            } else {
                paint2.setColor(-16720161);
            }
            canvas.drawPath(this.j, paint2);
            paint2.setColor(-1);
            rectF.set(pl.M(f9), pl.M(14.0f), pl.M(f), pl.M(28.0f));
            canvas.drawOval(rectF, paint2);
            rectF.set(pl.M(24.0f), pl.M(14.0f), pl.M(36.0f), pl.M(28.0f));
            canvas.drawOval(rectF, paint2);
            paint2.setColor(i4);
            rectF.set(pl.M(14.0f), pl.M(18.0f), pl.M(19.0f), pl.M(24.0f));
            canvas.drawOval(rectF, paint2);
            rectF.set(pl.M(30.0f), pl.M(18.0f), pl.M(35.0f), pl.M(24.0f));
            canvas.drawOval(rectF, paint2);
            canvas.translate(pl.M(62.0f), 0.0f);
            i5++;
            f7 = f9;
            f8 = f;
            i4 = -16777216;
        }
        canvas.restore();
        if (this.h >= 1.0f) {
            this.d.run();
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.e;
        this.e = currentTimeMillis;
        if (j > 17) {
            j = 17;
        }
        float f10 = this.g;
        if (f10 >= 1.0f) {
            this.g = 0.0f;
            f10 = 0.0f;
        }
        float f11 = j;
        float f12 = (f11 / 400.0f) + f10;
        this.g = f12;
        if (f12 > 1.0f) {
            this.g = 1.0f;
        }
        float f13 = (f11 / 2000.0f) + this.h;
        this.h = f13;
        if (f13 > 1.0f) {
            this.h = 1.0f;
        }
        float f14 = (f11 / 200.0f) + this.i;
        this.i = f14;
        if (f14 >= 1.0f) {
            this.k = !this.k;
            this.i = 0.0f;
        }
        view.invalidate();
    }
}
