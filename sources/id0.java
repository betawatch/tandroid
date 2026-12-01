// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
