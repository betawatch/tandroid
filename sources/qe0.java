// default package

import android.window.BackEvent;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
