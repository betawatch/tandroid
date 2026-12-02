// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public interface gy5 extends oy2 {
    zh2 attachChild(ci2 ci2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    dda getChildren();

    kq3 invokeOnCompletion(st4 st4Var);

    kq3 invokeOnCompletion(boolean z, boolean z2, st4 st4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(dy2 dy2Var);

    boolean start();
}
