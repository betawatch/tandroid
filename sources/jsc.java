// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jsc {
    public final ul a;
    public ValueAnimator b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final wqc k;
    public final int l;
    public int m = 0;
    public float n = 0.0f;
    public int o;
    public int p;
    public boolean q;
    public ValueAnimator r;

    public jsc(TLRPC.User user, wqc wqcVar, int i) {
        this.k = wqcVar;
        this.l = i;
        boolean e = oa6.e(512);
        long o = jfc.o(user);
        if (!e || o == 0) {
            return;
        }
        ul ulVar = new ul(i, 13, wqcVar, false);
        this.a = ulVar;
        ulVar.j(o, false);
        ulVar.k(-16777216);
        ulVar.w = this.m;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.b = ofFloat;
        ofFloat.addUpdateListener(new fqc(this, wqcVar, (byte) 3));
        this.e = hl.M(12.0f) + this.c;
        this.f = hl.M(12.0f) + this.d;
        SecureRandom secureRandom = Utilities.b;
        this.c = hl.M(12.0f) + secureRandom.nextInt(hl.M(16.0f));
        this.d = hl.M(12.0f) + secureRandom.nextInt(hl.M(16.0f));
        this.b.setInterpolator(new LinearInterpolator());
        this.b.addListener(new isc(this));
        this.b.setDuration(2000L);
    }

    public final void a(Canvas canvas) {
        ul ulVar = this.a;
        if (ulVar == null) {
            return;
        }
        canvas.save();
        float f = this.n;
        canvas.scale(f, f, this.o / 2.0f, hl.M(300.0f));
        canvas.translate(this.i - this.p, this.j);
        int i = this.g;
        int i2 = this.h;
        int i3 = this.l;
        ulVar.setBounds(i, i2, i + i3, i3 + i2);
        ulVar.w = this.m;
        ulVar.draw(canvas);
        canvas.restore();
    }

    public final void b(int i, int i2) {
        nl nlVar;
        ul ulVar = this.a;
        if (ulVar != null) {
            this.i = i;
            this.j = i2;
            this.k.invalidate();
            if (this.q) {
                return;
            }
            byte b = 0;
            Drawable drawable = ulVar.f[0];
            if (!(drawable instanceof wl) || ((nlVar = ((wl) drawable).k) != null && nlVar.C())) {
                byte b2 = 1;
                this.q = true;
                this.p = this.i > this.o / 2 ? hl.M(12.0f) : -hl.M(12.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setInterpolator(new v43(0.34d, 1.36d, 0.64d, 1.0d));
                ofFloat.addUpdateListener(new hsc(this, b));
                ofFloat.setDuration(350L);
                ofFloat.setStartDelay(180L);
                ofFloat.start();
                ValueAnimator ofInt = ValueAnimator.ofInt(0, lq7.d4, lq7.d4);
                ofInt.setInterpolator(v43.f);
                ofInt.addUpdateListener(new hsc(this, b2));
                ofInt.setStartDelay(180L);
                ofInt.setDuration(350L);
                ofInt.start();
            }
        }
    }
}
