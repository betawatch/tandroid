// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sf0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(sf0.class, "notCompletedCount$volatile");
    public final gk3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public sf0(gk3[] gk3VarArr) {
        this.a = gk3VarArr;
        this.notCompletedCount$volatile = gk3VarArr.length;
    }
}
