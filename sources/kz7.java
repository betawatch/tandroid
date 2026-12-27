// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kz7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ o03 c;

    public kz7(o03 o03Var, pf3 pf3Var, Executor executor) {
        this.c = o03Var;
        this.a = new WeakReference(pf3Var);
        this.b = executor;
    }
}
