// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
