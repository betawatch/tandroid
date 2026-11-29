// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public interface ax5 extends qy2 {
    ei2 attachChild(hi2 hi2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    yaa getChildren();

    lq3 invokeOnCompletion(ws4 ws4Var);

    lq3 invokeOnCompletion(boolean z, boolean z2, ws4 ws4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(fy2 fy2Var);

    boolean start();
}
