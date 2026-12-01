// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sx4 implements k5b {
    public final TaskCompletionSource a;

    public sx4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // k5b
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // k5b
    public final boolean b(sa0 sa0Var) {
        int i = sa0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(sa0Var.a);
        return true;
    }
}
