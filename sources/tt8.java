// default package

import android.os.Handler;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tt8 implements w66 {
    public static final tt8 r = new tt8();
    public int a;
    public int b;
    public Handler e;
    public final ke8 h;
    public final ej4 n;
    public boolean c = true;
    public boolean d = true;
    public final y66 f = new y66(this);

    public tt8() {
        byte b = 26;
        this.h = new ke8(this, b);
        this.n = new ej4(this, b);
    }

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(m66.ON_RESUME);
                this.c = false;
            } else {
                Handler handler = this.e;
                handler.getClass();
                handler.removeCallbacks(this.h);
            }
        }
    }

    @Override // w66
    public final y66 m() {
        return this.f;
    }
}
