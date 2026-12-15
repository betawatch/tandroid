// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
