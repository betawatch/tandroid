// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
