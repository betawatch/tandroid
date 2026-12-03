// default package

import android.window.BackEvent;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ee0 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public ee0(BackEvent backEvent) {
        lo loVar = lo.a;
        float d = loVar.d(backEvent);
        float e = loVar.e(backEvent);
        float b = loVar.b(backEvent);
        int c = loVar.c(backEvent);
        this.a = d;
        this.b = e;
        this.c = b;
        this.d = c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
