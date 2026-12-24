// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class a05 implements ecb {
    public final TaskCompletionSource a;

    public a05(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // ecb
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // ecb
    public final boolean b(rb0 rb0Var) {
        int i = rb0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(rb0Var.a);
        return true;
    }
}
