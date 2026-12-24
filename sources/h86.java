// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public interface h86 extends i23 {
    nl2 attachChild(ql2 ql2Var);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    tqa getChildren();

    aw3 invokeOnCompletion(c15 c15Var);

    aw3 invokeOnCompletion(boolean z, boolean z2, c15 c15Var);

    boolean isActive();

    boolean isCancelled();

    Object join(x13 x13Var);

    boolean start();
}
