// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public interface v06 extends rz2 {
    vi2 attachChild(yi2 yi2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    fga getChildren();

    or3 invokeOnCompletion(fv4 fv4Var);

    or3 invokeOnCompletion(boolean z, boolean z2, fv4 fv4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(gz2 gz2Var);

    boolean start();
}
