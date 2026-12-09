// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fz4 implements x8b {
    public final TaskCompletionSource a;

    public fz4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // x8b
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // x8b
    public final boolean b(qb0 qb0Var) {
        int i = qb0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(qb0Var.a);
        return true;
    }
}
