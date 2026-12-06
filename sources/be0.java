// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class be0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(be0.class, "notCompletedCount$volatile");
    public final xf3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public be0(xf3[] xf3VarArr) {
        this.a = xf3VarArr;
        this.notCompletedCount$volatile = xf3VarArr.length;
    }
}
