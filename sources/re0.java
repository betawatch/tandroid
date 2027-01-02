// default package

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class re0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(re0.class, "notCompletedCount$volatile");
    public final ie3[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public re0(ie3[] ie3VarArr) {
        this.a = ie3VarArr;
        this.notCompletedCount$volatile = ie3VarArr.length;
    }
}
