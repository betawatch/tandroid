// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class v45 implements wib {
    public final TaskCompletionSource a;

    public v45(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // wib
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // wib
    public final boolean b(ad0 ad0Var) {
        int i = ad0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(ad0Var.a);
        return true;
    }
}
