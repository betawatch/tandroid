// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public interface fw5 extends tx2 {
    fh2 attachChild(ih2 ih2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    saa getChildren();

    op3 invokeOnCompletion(rs4 rs4Var);

    op3 invokeOnCompletion(boolean z, boolean z2, rs4 rs4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(ix2 ix2Var);

    boolean start();
}
