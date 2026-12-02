// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
