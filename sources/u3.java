// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class u3 {
    public static final u3 c;
    public static final u3 d;
    public final boolean a;
    public final CancellationException b;

    static {
        if (b4.d) {
            d = null;
            c = null;
        } else {
            d = new u3(false, null);
            c = new u3(true, null);
        }
    }

    public u3(boolean z, CancellationException cancellationException) {
        this.a = z;
        this.b = cancellationException;
    }
}
