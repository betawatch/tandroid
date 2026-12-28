// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class v05 implements r8b {
    public final TaskCompletionSource a;

    public v05(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // r8b
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // r8b
    public final boolean b(kc0 kc0Var) {
        int i = kc0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(kc0Var.a);
        return true;
    }
}
