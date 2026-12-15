// default package

import android.window.BackEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class qe0 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public qe0(BackEvent backEvent) {
        zo zoVar = zo.a;
        float d = zoVar.d(backEvent);
        float e = zoVar.e(backEvent);
        float b = zoVar.b(backEvent);
        int c = zoVar.c(backEvent);
        this.a = d;
        this.b = e;
        this.c = b;
        this.d = c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
