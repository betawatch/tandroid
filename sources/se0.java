// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class se0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(se0.class, "notCompletedCount$volatile");
    public final bj3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public se0(bj3[] bj3VarArr) {
        this.a = bj3VarArr;
        this.notCompletedCount$volatile = bj3VarArr.length;
    }
}
