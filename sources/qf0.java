// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qf0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(qf0.class, "notCompletedCount$volatile");
    public final xj3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public qf0(xj3[] xj3VarArr) {
        this.a = xj3VarArr;
        this.notCompletedCount$volatile = xj3VarArr.length;
    }
}
