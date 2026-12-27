// default package

import android.os.Handler;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class q59 implements fg6 {
    public static final q59 r = new q59();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final hg6 f = new hg6(this);
    public final vp8 h = new vp8(this, 24);
    public final qs8 n = new qs8((Object) this, (byte) 2);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(vf6.ON_RESUME);
                this.c = false;
            } else {
                Handler handler = this.e;
                handler.getClass();
                handler.removeCallbacks(this.h);
            }
        }
    }

    @Override // fg6
    public final hg6 m() {
        return this.f;
    }
}
