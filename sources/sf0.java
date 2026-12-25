// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sf0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(sf0.class, "notCompletedCount$volatile");
    public final ek3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public sf0(ek3[] ek3VarArr) {
        this.a = ek3VarArr;
        this.notCompletedCount$volatile = ek3VarArr.length;
    }
}
