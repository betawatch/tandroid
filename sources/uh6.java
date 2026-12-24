// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class uh6 {
    public final tn1 a;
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
    public final h8c p;

    public uh6(tn1 tn1Var, boolean z, h8c h8cVar) {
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
        this.p = h8cVar;
        this.a = tn1Var;
        paint2.setStrokeWidth(cn.O(2.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        if (!ji0.E1) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
        }
        paint2.setColor(tn1Var.h);
        paint.setStrokeWidth(cn.O(1.0f));
        paint.setStyle(style);
        paint.setColor(tn1Var.h);
        paint3.setStrokeWidth(cn.O(10.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(tn1Var.h);
        long[] jArr = tn1Var.a;
        int length = jArr.length;
        this.k = new float[z ? length << 3 : length << 2];
        int length2 = jArr.length;
        this.l = new float[z ? length2 << 3 : length2 << 2];
    }

    public void a() {
        int i;
        tn1 tn1Var = this.a;
        int i2 = tn1Var.g;
        h8c h8cVar = this.p;
        if (i2 < 0 || !l8c.e1(i2)) {
            i = or2.h(l8c.u0(l8c.X5, h8cVar)) < 0.5d ? tn1Var.i : tn1Var.h;
            this.m = i;
        } else {
            i = l8c.u0(tn1Var.g, h8cVar);
            this.m = i;
        }
        this.c.setColor(i);
        this.b.setColor(this.m);
        this.d.setColor(this.m);
    }
}
