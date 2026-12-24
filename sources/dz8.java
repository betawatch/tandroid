// default package

import android.os.Handler;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class dz8 implements ma6 {
    public static final dz8 r = new dz8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final oa6 f = new oa6(this);
    public final zm8 h = new zm8(this, 17);
    public final pr4 n = new pr4((Object) this, (byte) 28);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(ca6.ON_RESUME);
                this.c = false;
            } else {
                Handler handler = this.e;
                handler.getClass();
                handler.removeCallbacks(this.h);
            }
        }
    }

    @Override // ma6
    public final oa6 m() {
        return this.f;
    }
}
