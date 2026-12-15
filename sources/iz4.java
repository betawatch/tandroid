// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class iz4 implements fab {
    public final umc a;
    public final TaskCompletionSource b;

    public iz4(umc umcVar, TaskCompletionSource taskCompletionSource) {
        this.a = umcVar;
        this.b = taskCompletionSource;
    }

    @Override // fab
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // fab
    public final boolean b(rb0 rb0Var) {
        if (rb0Var.b == 4 && !this.a.a(rb0Var)) {
            String str = rb0Var.c;
            if (str != null) {
                this.b.setResult(new ib0(rb0Var.e, rb0Var.f, str));
                return true;
            }
            oad.f("Null token");
        }
        return false;
    }
}
