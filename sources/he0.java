// default package

import android.window.BackEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class he0 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public he0(BackEvent backEvent) {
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
