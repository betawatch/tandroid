// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class ga6 {
    public final wl1 a;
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
    public final ewb p;

    public ga6(wl1 wl1Var, boolean z, ewb ewbVar) {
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
        this.p = ewbVar;
        this.a = wl1Var;
        paint2.setStrokeWidth(am.O(2.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        if (!xg0.B1) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
        }
        paint2.setColor(wl1Var.h);
        paint.setStrokeWidth(am.O(1.0f));
        paint.setStyle(style);
        paint.setColor(wl1Var.h);
        paint3.setStrokeWidth(am.O(10.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(wl1Var.h);
        long[] jArr = wl1Var.a;
        int length = jArr.length;
        this.k = new float[z ? length << 3 : length << 2];
        int length2 = jArr.length;
        this.l = new float[z ? length2 << 3 : length2 << 2];
    }

    public void a() {
        int i;
        wl1 wl1Var = this.a;
        int i2 = wl1Var.g;
        ewb ewbVar = this.p;
        if (i2 < 0 || !jwb.f1(i2)) {
            i = vo2.h(jwb.w0(jwb.d6, ewbVar)) < 0.5d ? wl1Var.i : wl1Var.h;
            this.m = i;
        } else {
            i = jwb.w0(wl1Var.g, ewbVar);
            this.m = i;
        }
        this.c.setColor(i);
        this.b.setColor(this.m);
        this.d.setColor(this.m);
    }
}
