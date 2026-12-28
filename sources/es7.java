// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class es7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ ux2 c;

    public es7(ux2 ux2Var, sc3 sc3Var, Executor executor) {
        this.c = ux2Var;
        this.a = new WeakReference(sc3Var);
        this.b = executor;
    }
}
