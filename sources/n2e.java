// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class n2e {
    public static final n2e b;
    public static final n2e c;
    public final CancellationException a;

    static {
        if (eef.d) {
            c = null;
            b = null;
        } else {
            c = new n2e(null);
            b = new n2e(null);
        }
    }

    public n2e(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
