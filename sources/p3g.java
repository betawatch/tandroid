// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class p3g {
    public static final p3g b;
    public static final p3g c;
    public final CancellationException a;

    static {
        if (dfh.d) {
            c = null;
            b = null;
        } else {
            c = new p3g(null);
            b = new p3g(null);
        }
    }

    public p3g(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
