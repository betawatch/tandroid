// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qwc {
    public final nm a;
    public ValueAnimator b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final bvc k;
    public final int l;
    public int m = 0;
    public float n = 0.0f;
    public int o;
    public int p;
    public boolean q;
    public ValueAnimator r;

    public qwc(TLRPC.User user, bvc bvcVar, int i) {
        this.k = bvcVar;
        this.l = i;
        boolean e = ae6.e(512);
        long o = rjc.o(user);
        if (!e || o == 0) {
            return;
        }
        nm nmVar = new nm(i, 13, bvcVar, false);
        this.a = nmVar;
        nmVar.j(o, false);
        nmVar.k(-16777216);
        nmVar.w = this.m;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.b = ofFloat;
        ofFloat.addUpdateListener(new jdb(this, bvcVar, (byte) 6));
        this.e = am.M(12.0f) + this.c;
        this.f = am.M(12.0f) + this.d;
        SecureRandom secureRandom = Utilities.b;
        this.c = am.M(12.0f) + secureRandom.nextInt(am.M(16.0f));
        this.d = am.M(12.0f) + secureRandom.nextInt(am.M(16.0f));
        this.b.setInterpolator(new LinearInterpolator());
        this.b.addListener(new pwc(this));
        this.b.setDuration(2000L);
    }

    public final void a(Canvas canvas) {
        nm nmVar = this.a;
        if (nmVar == null) {
            return;
        }
        canvas.save();
        float f = this.n;
        canvas.scale(f, f, this.o / 2.0f, am.M(300.0f));
        canvas.translate(this.i - this.p, this.j);
        int i = this.g;
        int i2 = this.h;
        int i3 = this.l;
        nmVar.setBounds(i, i2, i + i3, i3 + i2);
        nmVar.w = this.m;
        nmVar.draw(canvas);
        canvas.restore();
    }

    public final void b(int i, int i2) {
        gm gmVar;
        nm nmVar = this.a;
        if (nmVar != null) {
            this.i = i;
            this.j = i2;
            this.k.invalidate();
            if (this.q) {
                return;
            }
            byte b = 0;
            Drawable drawable = nmVar.f[0];
            if (!(drawable instanceof pm) || ((gmVar = ((pm) drawable).k) != null && gmVar.C())) {
                byte b2 = 1;
                this.q = true;
                this.p = this.i > this.o / 2 ? am.M(12.0f) : -am.M(12.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setInterpolator(new r63(0.34d, 1.36d, 0.64d, 1.0d));
                ofFloat.addUpdateListener(new owc(this, b));
                ofFloat.setDuration(350L);
                ofFloat.setStartDelay(180L);
                ofFloat.start();
                ValueAnimator ofInt = ValueAnimator.ofInt(0, ru7.d4, ru7.d4);
                ofInt.setInterpolator(r63.f);
                ofInt.addUpdateListener(new owc(this, b2));
                ofInt.setStartDelay(180L);
                ofInt.setDuration(350L);
                ofInt.start();
            }
        }
    }
}
