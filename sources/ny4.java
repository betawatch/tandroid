// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ny4 implements e6b {
    public final TaskCompletionSource a;

    public ny4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // e6b
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // e6b
    public final boolean b(gb0 gb0Var) {
        int i = gb0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(gb0Var.a);
        return true;
    }
}
