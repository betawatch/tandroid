// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pke {
    public static final pke b;
    public static final pke c;
    public final CancellationException a;

    static {
        if (dwf.d) {
            c = null;
            b = null;
        } else {
            c = new pke(null);
            b = new pke(null);
        }
    }

    public pke(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
