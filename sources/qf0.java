// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qf0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(qf0.class, "notCompletedCount$volatile");
    public final wj3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public qf0(wj3[] wj3VarArr) {
        this.a = wj3VarArr;
        this.notCompletedCount$volatile = wj3VarArr.length;
    }
}
