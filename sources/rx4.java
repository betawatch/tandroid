// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
