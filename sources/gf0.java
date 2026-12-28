// default package

import android.window.BackEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gf0 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public gf0(BackEvent backEvent) {
        lp lpVar = lp.a;
        float d = lpVar.d(backEvent);
        float e = lpVar.e(backEvent);
        float b = lpVar.b(backEvent);
        int c = lpVar.c(backEvent);
        this.a = d;
        this.b = e;
        this.c = b;
        this.d = c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
