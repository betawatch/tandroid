// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bz4 implements b8b {
    public final TaskCompletionSource a;

    public bz4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // b8b
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // b8b
    public final boolean b(lb0 lb0Var) {
        int i = lb0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(lb0Var.a);
        return true;
    }
}
