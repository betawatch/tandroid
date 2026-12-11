// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dz4 implements s8b {
    public final TaskCompletionSource a;

    public dz4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // s8b
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // s8b
    public final boolean b(qb0 qb0Var) {
        int i = qb0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(qb0Var.a);
        return true;
    }
}
