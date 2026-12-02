// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class rx4 implements l5b {
    public final TaskCompletionSource a;

    public rx4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // l5b
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // l5b
    public final boolean b(sa0 sa0Var) {
        int i = sa0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(sa0Var.a);
        return true;
    }
}
