// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nz4 implements lab {
    public final gnc a;
    public final TaskCompletionSource b;

    public nz4(gnc gncVar, TaskCompletionSource taskCompletionSource) {
        this.a = gncVar;
        this.b = taskCompletionSource;
    }

    @Override // lab
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // lab
    public final boolean b(rb0 rb0Var) {
        if (rb0Var.b == 4 && !this.a.a(rb0Var)) {
            String str = rb0Var.c;
            if (str != null) {
                this.b.setResult(new ib0(rb0Var.e, rb0Var.f, str));
                return true;
            }
            bbd.f("Null token");
        }
        return false;
    }
}
