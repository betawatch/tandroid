// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class on7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ ex2 c;

    public on7(ex2 ex2Var, sb3 sb3Var, Executor executor) {
        this.c = ex2Var;
        this.a = new WeakReference(sb3Var);
        this.b = executor;
    }
}
