// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class he0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(he0.class, "notCompletedCount$volatile");
    public final ng3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public he0(ng3[] ng3VarArr) {
        this.a = ng3VarArr;
        this.notCompletedCount$volatile = ng3VarArr.length;
    }
}
