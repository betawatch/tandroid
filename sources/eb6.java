// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class eb6 {
    public final zl1 a;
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
    public final yxb p;

    public eb6(zl1 zl1Var, boolean z, yxb yxbVar) {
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
        this.p = yxbVar;
        this.a = zl1Var;
        paint2.setStrokeWidth(bm.O(2.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        if (!xg0.B1) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
        }
        paint2.setColor(zl1Var.h);
        paint.setStrokeWidth(bm.O(1.0f));
        paint.setStyle(style);
        paint.setColor(zl1Var.h);
        paint3.setStrokeWidth(bm.O(10.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(zl1Var.h);
        long[] jArr = zl1Var.a;
        int length = jArr.length;
        this.k = new float[z ? length << 3 : length << 2];
        int length2 = jArr.length;
        this.l = new float[z ? length2 << 3 : length2 << 2];
    }

    public void a() {
        int i;
        zl1 zl1Var = this.a;
        int i2 = zl1Var.g;
        yxb yxbVar = this.p;
        if (i2 < 0 || !cyb.d1(i2)) {
            i = hp2.h(cyb.u0(cyb.X5, yxbVar)) < 0.5d ? zl1Var.i : zl1Var.h;
            this.m = i;
        } else {
            i = cyb.u0(zl1Var.g, yxbVar);
            this.m = i;
        }
        this.c.setColor(i);
        this.b.setColor(this.m);
        this.d.setColor(this.m);
    }
}
