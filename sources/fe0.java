// default package

import android.window.BackEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fe0 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public fe0(BackEvent backEvent) {
        mo moVar = mo.a;
        float d = moVar.d(backEvent);
        float e = moVar.e(backEvent);
        float b = moVar.b(backEvent);
        int c = moVar.c(backEvent);
        this.a = d;
        this.b = e;
        this.c = b;
        this.d = c;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
