// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public interface r16 extends b03 {
    hj2 attachChild(kj2 kj2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    fha getChildren();

    ds3 invokeOnCompletion(sv4 sv4Var);

    ds3 invokeOnCompletion(boolean z, boolean z2, sv4 sv4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(qz2 qz2Var);

    boolean start();
}
