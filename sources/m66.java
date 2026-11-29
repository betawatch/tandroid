// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class m66 {
    public final nl1 a;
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
    public final wqb p;

    public m66(nl1 nl1Var, boolean z, wqb wqbVar) {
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
        this.p = wqbVar;
        this.a = nl1Var;
        paint2.setStrokeWidth(hm.N(2.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        if (!pg0.B1) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
        }
        paint2.setColor(nl1Var.h);
        paint.setStrokeWidth(hm.N(1.0f));
        paint.setStyle(style);
        paint.setColor(nl1Var.h);
        paint3.setStrokeWidth(hm.N(10.0f));
        paint3.setStyle(style);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(nl1Var.h);
        long[] jArr = nl1Var.a;
        int length = jArr.length;
        this.k = new float[z ? length << 3 : length << 2];
        int length2 = jArr.length;
        this.l = new float[z ? length2 << 3 : length2 << 2];
    }

    public void a() {
        int i;
        nl1 nl1Var = this.a;
        int i2 = nl1Var.g;
        wqb wqbVar = this.p;
        if (i2 < 0 || !brb.d1(i2)) {
            i = co2.h(brb.v0(brb.d6, wqbVar)) < 0.5d ? nl1Var.i : nl1Var.h;
            this.m = i;
        } else {
            i = brb.v0(nl1Var.g, wqbVar);
            this.m = i;
        }
        this.c.setColor(i);
        this.b.setColor(this.m);
        this.d.setColor(this.m);
    }
}
