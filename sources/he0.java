// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class he0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(he0.class, "notCompletedCount$volatile");
    public final kg3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public he0(kg3[] kg3VarArr) {
        this.a = kg3VarArr;
        this.notCompletedCount$volatile = kg3VarArr.length;
    }
}
