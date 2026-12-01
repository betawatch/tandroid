// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class p3e {
    public static final p3e b;
    public static final p3e c;
    public final CancellationException a;

    static {
        if (gff.d) {
            c = null;
            b = null;
        } else {
            c = new p3e(null);
            b = new p3e(null);
        }
    }

    public p3e(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
