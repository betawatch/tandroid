// default package

import android.os.Handler;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class r49 implements dg6 {
    public static final r49 r = new r49();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final fg6 f = new fg6(this);
    public final vo8 h = new vo8(this, 24);
    public final qr8 n = new qr8((Object) this, (byte) 2);

    public final void a() {
        int i = this.b + 1;
        this.b = i;
        if (i == 1) {
            if (this.c) {
                this.f.e(tf6.ON_RESUME);
                this.c = false;
            } else {
                Handler handler = this.e;
                handler.getClass();
                handler.removeCallbacks(this.h);
            }
        }
    }

    @Override // dg6
    public final fg6 m() {
        return this.f;
    }
}
