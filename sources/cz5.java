// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public interface cz5 extends iz2 {
    ni2 attachChild(qi2 qi2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    sda getChildren();

    gr3 invokeOnCompletion(nu4 nu4Var);

    gr3 invokeOnCompletion(boolean z, boolean z2, nu4 nu4Var);

    boolean isActive();

    boolean isCancelled();

    Object join(xy2 xy2Var);

    boolean start();
}
