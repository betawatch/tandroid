// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public interface hy5 extends oy2 {
    zh2 attachChild(ci2 ci2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    cda getChildren();

    lq3 invokeOnCompletion(tt4 tt4Var);

    lq3 invokeOnCompletion(boolean z, boolean z2, tt4 tt4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(dy2 dy2Var);

    boolean start();
}
