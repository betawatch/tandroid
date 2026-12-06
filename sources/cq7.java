// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cq7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ ay2 c;

    public cq7(ay2 ay2Var, oc3 oc3Var, Executor executor) {
        this.c = ay2Var;
        this.a = new WeakReference(oc3Var);
        this.b = executor;
    }
}
