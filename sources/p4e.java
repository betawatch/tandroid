// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class p4e {
    public static final p4e b;
    public static final p4e c;
    public final CancellationException a;

    static {
        if (ggf.d) {
            c = null;
            b = null;
        } else {
            c = new p4e(null);
            b = new p4e(null);
        }
    }

    public p4e(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
