// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nz7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ w03 c;

    public nz7(w03 w03Var, xf3 xf3Var, Executor executor) {
        this.c = w03Var;
        this.a = new WeakReference(xf3Var);
        this.b = executor;
    }
}
