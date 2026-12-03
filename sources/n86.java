// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class n86 {
    public final pl1 a;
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
    public final stb p;

    public n86(pl1 pl1Var, boolean z, stb stbVar) {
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
        this.p = stbVar;
        this.a = pl1Var;
        paint2.setStrokeWidth(pl.O(2.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        if (!ng0.B1) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
        }
        paint2.setColor(pl1Var.h);
        paint.setStrokeWidth(pl.O(1.0f));
        paint.setStyle(style);
        paint.setColor(pl1Var.h);
        paint3.setStrokeWidth(pl.O(10.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(pl1Var.h);
        long[] jArr = pl1Var.a;
        int length = jArr.length;
        this.k = new float[z ? length << 3 : length << 2];
        int length2 = jArr.length;
        this.l = new float[z ? length2 << 3 : length2 << 2];
    }

    public void a() {
        int i;
        pl1 pl1Var = this.a;
        int i2 = pl1Var.g;
        stb stbVar = this.p;
        if (i2 < 0 || !wtb.d1(i2)) {
            i = mo2.h(wtb.v0(wtb.d6, stbVar)) < 0.5d ? pl1Var.i : pl1Var.h;
            this.m = i;
        } else {
            i = wtb.v0(pl1Var.g, stbVar);
            this.m = i;
        }
        this.c.setColor(i);
        this.b.setColor(this.m);
        this.d.setColor(this.m);
    }
}
