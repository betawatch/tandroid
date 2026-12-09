// default package

import android.window.BackEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pe0 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public pe0(BackEvent backEvent) {
        yo yoVar = yo.a;
        float d = yoVar.d(backEvent);
        float e = yoVar.e(backEvent);
        float b = yoVar.b(backEvent);
        int c = yoVar.c(backEvent);
        this.a = d;
        this.b = e;
        this.c = b;
        this.d = c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
