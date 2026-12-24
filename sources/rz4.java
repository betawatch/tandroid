// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class rz4 implements ecb {
    public final gqc a;
    public final TaskCompletionSource b;

    public rz4(gqc gqcVar, TaskCompletionSource taskCompletionSource) {
        this.a = gqcVar;
        this.b = taskCompletionSource;
    }

    @Override // ecb
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // ecb
    public final boolean b(rb0 rb0Var) {
        if (rb0Var.b == 4 && !this.a.a(rb0Var)) {
            String str = rb0Var.c;
            if (str != null) {
                this.b.setResult(new ib0(rb0Var.e, rb0Var.f, str));
                return true;
            }
            hed.e("Null token");
        }
        return false;
    }
}
