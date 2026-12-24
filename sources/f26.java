// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public interface f26 extends yz2 {
    hj2 attachChild(kj2 kj2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    eja getChildren();

    hs3 invokeOnCompletion(aw4 aw4Var);

    hs3 invokeOnCompletion(boolean z, boolean z2, aw4 aw4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(nz2 nz2Var);

    boolean start();
}
