// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public interface i26 extends hz2 {
    si2 attachChild(vi2 vi2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    cia getChildren();

    us3 invokeOnCompletion(xw4 xw4Var);

    us3 invokeOnCompletion(boolean z, boolean z2, xw4 xw4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(wy2 wy2Var);

    boolean start();
}
