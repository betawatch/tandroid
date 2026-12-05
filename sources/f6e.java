// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class f6e {
    public static final f6e b;
    public static final f6e c;
    public final CancellationException a;

    static {
        if (vhf.d) {
            c = null;
            b = null;
        } else {
            c = new f6e(null);
            b = new f6e(null);
        }
    }

    public f6e(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
