// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class h1e {
    public static final h1e b;
    public static final h1e c;
    public final CancellationException a;

    static {
        if (ycf.d) {
            c = null;
            b = null;
        } else {
            c = new h1e(null);
            b = new h1e(null);
        }
    }

    public h1e(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
