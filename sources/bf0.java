// default package

import android.window.BackEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bf0 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public bf0(BackEvent backEvent) {
        ap apVar = ap.a;
        float d = apVar.d(backEvent);
        float e = apVar.e(backEvent);
        float b = apVar.b(backEvent);
        int c = apVar.c(backEvent);
        this.a = d;
        this.b = e;
        this.c = b;
        this.d = c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
