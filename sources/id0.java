// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class id0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(id0.class, "notCompletedCount$volatile");
    public final ye3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public id0(ye3[] ye3VarArr) {
        this.a = ye3VarArr;
        this.notCompletedCount$volatile = ye3VarArr.length;
    }
}
