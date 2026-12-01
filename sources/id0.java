// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
