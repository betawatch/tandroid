// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public interface e86 extends g23 {
    ll2 attachChild(ol2 ol2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    tpa getChildren();

    yv3 invokeOnCompletion(a15 a15Var);

    yv3 invokeOnCompletion(boolean z, boolean z2, a15 a15Var);

    boolean isActive();

    boolean isCancelled();

    Object join(v13 v13Var);

    boolean start();
}
