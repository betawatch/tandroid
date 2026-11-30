// default package

import android.window.BackEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hd0 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public hd0(BackEvent backEvent) {
        yn ynVar = yn.a;
        float d = ynVar.d(backEvent);
        float e = ynVar.e(backEvent);
        float b = ynVar.b(backEvent);
        int c = ynVar.c(backEvent);
        this.a = d;
        this.b = e;
        this.c = b;
        this.d = c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
