// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
