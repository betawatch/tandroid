// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kp7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ vx2 c;

    public kp7(vx2 vx2Var, jc3 jc3Var, Executor executor) {
        this.c = vx2Var;
        this.a = new WeakReference(jc3Var);
        this.b = executor;
    }
}
