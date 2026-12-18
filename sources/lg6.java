// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class lg6 {
    public final vm1 a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Path e;
    public final Path f;
    public final Path g;
    public ValueAnimator h;
    public ValueAnimator i;
    public int j;
    public final float[] k;
    public final float[] l;
    public int m;
    public boolean n;
    public float o;
    public final f6c p;

    public lg6(vm1 vm1Var, boolean z, f6c f6cVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        Paint paint3 = new Paint(1);
        this.d = paint3;
        this.e = new Path();
        this.f = new Path();
        this.g = new Path();
        this.n = true;
        this.o = 1.0f;
        this.p = f6cVar;
        this.a = vm1Var;
        paint2.setStrokeWidth(cm.O(2.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        if (!ih0.E1) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
        }
        paint2.setColor(vm1Var.h);
        paint.setStrokeWidth(cm.O(1.0f));
        paint.setStyle(style);
        paint.setColor(vm1Var.h);
        paint3.setStrokeWidth(cm.O(10.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(vm1Var.h);
        long[] jArr = vm1Var.a;
        int length = jArr.length;
        this.k = new float[z ? length << 3 : length << 2];
        int length2 = jArr.length;
        this.l = new float[z ? length2 << 3 : length2 << 2];
    }

    public void a() {
        int i;
        vm1 vm1Var = this.a;
        int i2 = vm1Var.g;
        f6c f6cVar = this.p;
        if (i2 < 0 || !j6c.d1(i2)) {
            i = lq2.h(j6c.u0(j6c.X5, f6cVar)) < 0.5d ? vm1Var.i : vm1Var.h;
            this.m = i;
        } else {
            i = j6c.u0(vm1Var.g, f6cVar);
            this.m = i;
        }
        this.c.setColor(i);
        this.b.setColor(this.m);
        this.d.setColor(this.m);
    }
}
