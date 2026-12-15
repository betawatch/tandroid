// default package

import android.os.Handler;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ix8 implements v96 {
    public static final ix8 r = new ix8();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final x96 f = new x96(this);
    public final dl8 h = new dl8(this, 18);
    public final hx8 n = new hx8((Object) this, (byte) 0);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(l96.ON_RESUME);
                this.c = false;
            } else {
                Handler handler = this.e;
                handler.getClass();
                handler.removeCallbacks(this.h);
            }
        }
    }

    @Override // v96
    public final x96 m() {
        return this.f;
    }
}
