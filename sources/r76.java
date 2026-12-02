// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class r76 {
    public final bl1 a;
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
    public final atb p;

    public r76(bl1 bl1Var, boolean z, atb atbVar) {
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
        this.p = atbVar;
        this.a = bl1Var;
        paint2.setStrokeWidth(gl.O(2.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        if (!zf0.B1) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
        }
        paint2.setColor(bl1Var.h);
        paint.setStrokeWidth(gl.O(1.0f));
        paint.setStyle(style);
        paint.setColor(bl1Var.h);
        paint3.setStrokeWidth(gl.O(10.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(bl1Var.h);
        long[] jArr = bl1Var.a;
        int length = jArr.length;
        this.k = new float[z ? length << 3 : length << 2];
        int length2 = jArr.length;
        this.l = new float[z ? length2 << 3 : length2 << 2];
    }

    public void a() {
        int i;
        bl1 bl1Var = this.a;
        int i2 = bl1Var.g;
        atb atbVar = this.p;
        if (i2 < 0 || !etb.d1(i2)) {
            i = yn2.h(etb.v0(etb.d6, atbVar)) < 0.5d ? bl1Var.i : bl1Var.h;
            this.m = i;
        } else {
            i = etb.v0(bl1Var.g, atbVar);
            this.m = i;
        }
        this.c.setColor(i);
        this.b.setColor(this.m);
        this.d.setColor(this.m);
    }
}
