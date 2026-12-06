// default package

import android.os.Handler;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mv8 implements u76 {
    public static final mv8 r = new mv8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final w76 f = new w76(this);
    public final dk8 h = new dk8(this, 13);
    public final kt4 n = new kt4((Object) this, (byte) 27);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(k76.ON_RESUME);
                this.c = false;
            } else {
                Handler handler = this.e;
                handler.getClass();
                handler.removeCallbacks(this.h);
            }
        }
    }

    @Override // u76
    public final w76 m() {
        return this.f;
    }
}
