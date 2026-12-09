// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class d7e {
    public static final d7e b;
    public static final d7e c;
    public final CancellationException a;

    static {
        if (uif.d) {
            c = null;
            b = null;
        } else {
            c = new d7e(null);
            b = new d7e(null);
        }
    }

    public d7e(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
