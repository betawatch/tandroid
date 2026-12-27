// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.style.CharacterStyle;
import android.view.ViewConfiguration;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qj6 {
    public static final ArrayList s = new ArrayList();
    public int a;
    public int b;
    public Paint c;
    public Paint d;
    public int e;
    public int f;
    public final CharacterStyle i;
    public final float j;
    public final float k;
    public Rect m;
    public float n;
    public final long q;
    public final ArrayList g = new ArrayList();
    public int h = 0;
    private final Path l = new Path();
    public long o = -1;
    public long p = -1;
    public final boolean r = !il6.e(360928);

    public qj6(CharacterStyle characterStyle, krd krdVar, float f, float f2, int i) {
        this.i = characterStyle;
        d(ord.u0(ord.we, krdVar));
        this.j = f;
        this.k = f2;
        this.q = (long) Math.min(ViewConfiguration.getTapTimeout() * 1.8f, ViewConfiguration.getLongPressTimeout() * 0.8f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(Canvas canvas) {
        boolean z;
        boolean z2;
        boolean z3;
        float f;
        boolean z4 = this.r;
        int M = z4 ? 0 : an.M(4.0f);
        boolean z5 = this.a != M;
        if (this.c == null) {
            Paint paint = new Paint(1);
            this.c = paint;
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            this.c.setColor(this.b);
            this.e = Color.alpha(this.b);
        }
        if (this.d == null) {
            Paint paint2 = new Paint(1);
            this.d = paint2;
            paint2.setStyle(Paint.Style.FILL_AND_STROKE);
            this.d.setColor(this.b);
            this.f = Color.alpha(this.b);
        }
        if (z5) {
            this.a = M;
            Paint paint3 = this.c;
            if (M <= 0) {
                paint3.setPathEffect(null);
                this.d.setPathEffect(null);
            } else {
                paint3.setPathEffect(new CornerPathEffect(this.a));
                this.d.setPathEffect(new CornerPathEffect(this.a));
            }
        }
        Rect rect = this.m;
        float f2 = this.k;
        float f3 = this.j;
        ArrayList arrayList = this.g;
        if (rect != null || this.h <= 0) {
            z = 0;
            z2 = z4;
            z3 = true;
            f = f3;
        } else {
            fj6 fj6Var = (fj6) arrayList.get(0);
            RectF rectF = an.P;
            fj6Var.computeBounds(rectF, false);
            this.m = new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            for (int i = 1; i < this.h; i++) {
                fj6 fj6Var2 = (fj6) arrayList.get(i);
                RectF rectF2 = an.P;
                fj6Var2.computeBounds(rectF2, false);
                Rect rect2 = this.m;
                rect2.left = Math.min(rect2.left, (int) rectF2.left);
                Rect rect3 = this.m;
                rect3.top = Math.min(rect3.top, (int) rectF2.top);
                Rect rect4 = this.m;
                rect4.right = Math.max(rect4.right, (int) rectF2.right);
                Rect rect5 = this.m;
                rect5.bottom = Math.max(rect5.bottom, (int) rectF2.bottom);
            }
            z = 0;
            z2 = z4;
            z3 = true;
            f = f3;
            this.n = (float) Math.sqrt(Math.max(Math.max(Math.pow(this.m.top - f2, 2.0d) + Math.pow(this.m.left - f3, 2.0d), Math.pow(this.m.top - f2, 2.0d) + Math.pow(this.m.right - f3, 2.0d)), Math.max(Math.pow(this.m.bottom - f2, 2.0d) + Math.pow(this.m.left - f3, 2.0d), Math.pow(this.m.bottom - f2, 2.0d) + Math.pow(this.m.right - f3, 2.0d))));
        }
        if (z2) {
            for (int i2 = z; i2 < this.h; i2++) {
                canvas.drawPath((Path) arrayList.get(i2), this.d);
            }
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.o;
            if (j < 0) {
                this.o = elapsedRealtime;
                j = elapsedRealtime;
            }
            float interpolation = d93.f.getInterpolation(Math.min(1.0f, (elapsedRealtime - j) / this.q));
            float min = 1.0f - (this.p < 0 ? 0.0f : Math.min(1.0f, Math.max(0.0f, ((elapsedRealtime - 75) - r11) / 100.0f)));
            this.c.setAlpha((int) (Math.min(1.0f, interpolation * 5.0f) * this.e * 0.2f * min));
            this.c.setStrokeWidth(Math.min(1.0f, 0.0f) * an.M(5.0f));
            for (int i3 = z; i3 < this.h; i3++) {
                ((fj6) arrayList.get(i3)).a();
                canvas.drawPath((Path) arrayList.get(i3), this.c);
            }
            this.d.setAlpha((int) (this.f * 0.8f * min));
            this.d.setStrokeWidth(Math.min(1.0f, 0.0f) * an.M(5.0f));
            if (interpolation < 1.0f) {
                float f4 = interpolation * this.n;
                canvas.save();
                this.l.reset();
                this.l.addCircle(f, f2, f4, Path.Direction.CW);
                canvas.clipPath(this.l);
                for (int i4 = z; i4 < this.h; i4++) {
                    canvas.drawPath((Path) arrayList.get(i4), this.d);
                }
                canvas.restore();
            } else {
                for (int i5 = z; i5 < this.h; i5++) {
                    canvas.drawPath((Path) arrayList.get(i5), this.d);
                }
            }
            if (interpolation < 1.0f || this.p >= 0) {
                return z3;
            }
        }
        return z;
    }

    public final fj6 b() {
        ArrayList arrayList = s;
        fj6 fj6Var = !arrayList.isEmpty() ? (fj6) arrayList.remove(0) : new fj6(true);
        fj6Var.c = !this.r;
        fj6Var.reset();
        ArrayList arrayList2 = this.g;
        arrayList2.add(fj6Var);
        this.h = arrayList2.size();
        return fj6Var;
    }

    public final void c() {
        ArrayList arrayList = this.g;
        if (arrayList.isEmpty()) {
            return;
        }
        s.addAll(arrayList);
        arrayList.clear();
        this.h = 0;
    }

    public final void d(int i) {
        this.b = i;
        Paint paint = this.c;
        if (paint != null) {
            paint.setColor(i);
            this.e = Color.alpha(i);
        }
        Paint paint2 = this.d;
        if (paint2 != null) {
            paint2.setColor(i);
            this.f = Color.alpha(i);
        }
    }
}
