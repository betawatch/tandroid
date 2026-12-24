// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class kce {
    public static final kce b;
    public static final kce c;
    public final CancellationException a;

    static {
        if (bof.d) {
            c = null;
            b = null;
        } else {
            c = new kce(null);
            b = new kce(null);
        }
    }

    public kce(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
