// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
