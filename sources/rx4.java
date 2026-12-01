// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
