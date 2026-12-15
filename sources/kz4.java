// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kz4 implements iab {
    public final bnc a;
    public final TaskCompletionSource b;

    public kz4(bnc bncVar, TaskCompletionSource taskCompletionSource) {
        this.a = bncVar;
        this.b = taskCompletionSource;
    }

    @Override // iab
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // iab
    public final boolean b(rb0 rb0Var) {
        if (rb0Var.b == 4 && !this.a.a(rb0Var)) {
            String str = rb0Var.c;
            if (str != null) {
                this.b.setResult(new ib0(rb0Var.e, rb0Var.f, str));
                return true;
            }
            xad.f("Null token");
        }
        return false;
    }
}
