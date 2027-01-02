// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fxf {
    public final cn a;
    public ValueAnimator b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final rvf k;
    public final int l;
    public int m = 0;
    public float n = 0.0f;
    public int o;
    public int p;
    public boolean q;
    public ValueAnimator r;

    public fxf(w8d w8dVar, rvf rvfVar, int i) {
        this.k = rvfVar;
        this.l = i;
        boolean e = a3i.e(512);
        long o = hif.o(w8dVar);
        if (!e || o == 0) {
            return;
        }
        cn cnVar = new cn(i, 13, rvfVar, false);
        this.a = cnVar;
        cnVar.j(o, false);
        cnVar.k(-16777216);
        cnVar.w = this.m;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.b = ofFloat;
        ofFloat.addUpdateListener(new m2b(this, rvfVar, (byte) 6));
        this.e = pm.M(12.0f) + this.c;
        this.f = pm.M(12.0f) + this.d;
        SecureRandom secureRandom = Utilities.b;
        this.c = pm.M(12.0f) + secureRandom.nextInt(pm.M(16.0f));
        this.d = pm.M(12.0f) + secureRandom.nextInt(pm.M(16.0f));
        this.b.setInterpolator(new LinearInterpolator());
        this.b.addListener(new hsf(this, (byte) 7));
        this.b.setDuration(2000L);
    }

    public final void a(Canvas canvas) {
        cn cnVar = this.a;
        if (cnVar == null) {
            return;
        }
        canvas.save();
        float f = this.n;
        canvas.scale(f, f, this.o / 2.0f, pm.M(300.0f));
        canvas.translate(this.i - this.p, this.j);
        int i = this.g;
        int i2 = this.h;
        int i3 = this.l;
        cnVar.setBounds(i, i2, i + i3, i3 + i2);
        cnVar.w = this.m;
        cnVar.draw(canvas);
        canvas.restore();
    }

    public final void b(int i, int i2) {
        vm vmVar;
        cn cnVar = this.a;
        if (cnVar != null) {
            this.i = i;
            this.j = i2;
            this.k.invalidate();
            if (this.q) {
                return;
            }
            byte b = 0;
            Drawable drawable = cnVar.f[0];
            if (!(drawable instanceof en) || ((vmVar = ((en) drawable).k) != null && vmVar.B())) {
                byte b2 = 1;
                this.q = true;
                this.p = this.i > this.o / 2 ? pm.M(12.0f) : -pm.M(12.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setInterpolator(new q33(0.34d, 1.36d, 0.64d, 1.0d));
                ofFloat.addUpdateListener(new exf(this, b));
                ofFloat.setDuration(350L);
                ofFloat.setStartDelay(180L);
                ofFloat.start();
                ValueAnimator ofInt = ValueAnimator.ofInt(0, jq7.d4, jq7.d4);
                ofInt.setInterpolator(q33.f);
                ofInt.addUpdateListener(new exf(this, b2));
                ofInt.setStartDelay(180L);
                ofInt.setDuration(350L);
                ofInt.start();
            }
        }
    }
}
