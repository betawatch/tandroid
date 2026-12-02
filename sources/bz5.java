// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public interface bz5 extends hz2 {
    mi2 attachChild(pi2 pi2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    sda getChildren();

    fr3 invokeOnCompletion(mu4 mu4Var);

    fr3 invokeOnCompletion(boolean z, boolean z2, mu4 mu4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(wy2 wy2Var);

    boolean start();
}
