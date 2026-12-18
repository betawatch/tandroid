// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class o35 implements eib {
    public final cwc a;
    public final TaskCompletionSource b;

    public o35(cwc cwcVar, TaskCompletionSource taskCompletionSource) {
        this.a = cwcVar;
        this.b = taskCompletionSource;
    }

    @Override // eib
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // eib
    public final boolean b(cc0 cc0Var) {
        if (cc0Var.b == 4 && !this.a.a(cc0Var)) {
            String str = cc0Var.c;
            if (str != null) {
                this.b.setResult(new tb0(cc0Var.e, cc0Var.f, str));
                return true;
            }
            ild.c("Null token");
        }
        return false;
    }
}
