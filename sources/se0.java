// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class se0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(se0.class, "notCompletedCount$volatile");
    public final mf3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public se0(mf3[] mf3VarArr) {
        this.a = mf3VarArr;
        this.notCompletedCount$volatile = mf3VarArr.length;
    }
}
