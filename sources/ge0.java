// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ge0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(ge0.class, "notCompletedCount$volatile");
    public final ag3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public ge0(ag3[] ag3VarArr) {
        this.a = ag3VarArr;
        this.notCompletedCount$volatile = ag3VarArr.length;
    }
}
