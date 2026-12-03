// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ly4 implements d6b {
    public final TaskCompletionSource a;

    public ly4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // d6b
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // d6b
    public final boolean b(fb0 fb0Var) {
        int i = fb0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(fb0Var.a);
        return true;
    }
}
