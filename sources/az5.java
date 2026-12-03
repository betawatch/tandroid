// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public interface az5 extends hz2 {
    mi2 attachChild(pi2 pi2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    rda getChildren();

    fr3 invokeOnCompletion(lu4 lu4Var);

    fr3 invokeOnCompletion(boolean z, boolean z2, lu4 lu4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(wy2 wy2Var);

    boolean start();
}
