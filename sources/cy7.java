// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cy7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ uz2 c;

    public cy7(uz2 uz2Var, ue3 ue3Var, Executor executor) {
        this.c = uz2Var;
        this.a = new WeakReference(ue3Var);
        this.b = executor;
    }
}
