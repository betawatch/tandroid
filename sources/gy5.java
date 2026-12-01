// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
