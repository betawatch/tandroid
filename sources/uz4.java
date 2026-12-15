// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class uz4 implements jab {
    public final TaskCompletionSource a;

    public uz4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // jab
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // jab
    public final boolean b(rb0 rb0Var) {
        int i = rb0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(rb0Var.a);
        return true;
    }
}
