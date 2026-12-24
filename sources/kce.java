// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class kce {
    public static final kce b;
    public static final kce c;
    public final CancellationException a;

    static {
        if (aof.d) {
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
