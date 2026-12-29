// default package

import android.os.Handler;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ty8 implements ha6 {
    public static final ty8 r = new ty8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final ja6 f = new ja6(this);
    public final zh8 h = new zh8(this, 29);
    public final nk4 n = new nk4(this);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(x96.ON_RESUME);
                this.c = false;
            } else {
                Handler handler = this.e;
                handler.getClass();
                handler.removeCallbacks(this.h);
            }
        }
    }

    @Override // ha6
    public final ja6 m() {
        return this.f;
    }
}
