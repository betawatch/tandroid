// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rz4 implements fab {
    public final TaskCompletionSource a;

    public rz4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // fab
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // fab
    public final boolean b(rb0 rb0Var) {
        int i = rb0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(rb0Var.a);
        return true;
    }
}
