// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ge0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(ge0.class, "notCompletedCount$volatile");
    public final bg3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public ge0(bg3[] bg3VarArr) {
        this.a = bg3VarArr;
        this.notCompletedCount$volatile = bg3VarArr.length;
    }
}
