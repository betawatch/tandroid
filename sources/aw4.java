// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class aw4 implements a3b {
    public final TaskCompletionSource a;

    public aw4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // a3b
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // a3b
    public final boolean b(ia0 ia0Var) {
        int i = ia0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(ia0Var.a);
        return true;
    }
}
