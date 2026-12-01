// default package

import android.os.Handler;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class jt8 implements k66 {
    public static final jt8 r = new jt8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final m66 f = new m66(this);
    public final bj8 h = new bj8(this, 9);
    public final li4 n = new li4((Object) this, (byte) 25);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(a66.ON_RESUME);
                this.c = false;
            } else {
                Handler handler = this.e;
                handler.getClass();
                handler.removeCallbacks(this.h);
            }
        }
    }

    @Override // k66
    public final m66 m() {
        return this.f;
    }
}
