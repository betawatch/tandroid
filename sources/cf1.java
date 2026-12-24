// default package

import android.animation.ValueAnimator;
import java.net.URL;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class cf1 {
    public int a;
    public long b;
    public Object c;

    public cf1(int i, URL url, long j) {
        this.a = i;
        this.c = url;
        this.b = j;
    }

    public final void a(vl0 vl0Var, gh9 gh9Var) {
        int i;
        int b = lcf.b(vl0Var);
        long j = vl0Var != null ? vl0Var.a : Long.MIN_VALUE;
        boolean z = j == this.b && this.a >= 0;
        this.b = j;
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.c = null;
        }
        if (!z || (i = this.a) == b) {
            this.a = b;
            gh9Var.a(b);
            return;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(i, b);
        ofInt.addUpdateListener(new fl(this, gh9Var, (byte) 28));
        ofInt.setInterpolator(a73.f);
        ofInt.setDuration(200L);
        this.c = ofInt;
        ofInt.start();
    }

    public final synchronized long b(int i) {
        if (i != 429 && (i < 500 || i >= 600)) {
            return 86400000L;
        }
        return (long) Math.min(Math.pow(2.0d, this.a) + ((long) (Math.random() * 1000.0d)), 1800000.0d);
    }

    public final synchronized boolean c() {
        boolean z;
        if (this.a != 0) {
            ((gqc) this.c).a.getClass();
            z = System.currentTimeMillis() > this.b;
        }
        return z;
    }

    public final synchronized void d() {
        this.a = 0;
    }

    public final synchronized void e(int i) {
        if ((i >= 200 && i < 300) || i == 401 || i == 404) {
            d();
            return;
        }
        this.a++;
        long b = b(i);
        ((gqc) this.c).a.getClass();
        this.b = System.currentTimeMillis() + b;
    }
}
