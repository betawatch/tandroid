// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public interface rz5 extends mz2 {
    ri2 attachChild(ui2 ui2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    kfa getChildren();

    lr3 invokeOnCompletion(av4 av4Var);

    lr3 invokeOnCompletion(boolean z, boolean z2, av4 av4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(bz2 bz2Var);

    boolean start();
}
