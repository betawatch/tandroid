// default package

import android.window.BackEvent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rd0 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public rd0(BackEvent backEvent) {
        xn xnVar = xn.a;
        float d = xnVar.d(backEvent);
        float e = xnVar.e(backEvent);
        float b = xnVar.b(backEvent);
        int c = xnVar.c(backEvent);
        this.a = d;
        this.b = e;
        this.c = b;
        this.d = c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
