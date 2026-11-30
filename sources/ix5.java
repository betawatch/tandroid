// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public interface ix5 extends vx2 {
    gh2 attachChild(jh2 jh2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    yba getChildren();

    rp3 invokeOnCompletion(ws4 ws4Var);

    rp3 invokeOnCompletion(boolean z, boolean z2, ws4 ws4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(kx2 kx2Var);

    boolean start();
}
