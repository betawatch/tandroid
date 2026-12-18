// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ije {
    public static final ije b;
    public static final ije c;
    public final CancellationException a;

    static {
        if (zuf.d) {
            c = null;
            b = null;
        } else {
            c = new ije(null);
            b = new ije(null);
        }
    }

    public ije(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
