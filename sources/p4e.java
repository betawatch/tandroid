// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
