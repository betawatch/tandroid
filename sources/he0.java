// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
