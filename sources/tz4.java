// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class tz4 implements iab {
    public final TaskCompletionSource a;

    public tz4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // iab
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // iab
    public final boolean b(rb0 rb0Var) {
        int i = rb0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(rb0Var.a);
        return true;
    }
}
