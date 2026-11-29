// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class mw4 implements g3b {
    public final vfc a;
    public final TaskCompletionSource b;

    public mw4(vfc vfcVar, TaskCompletionSource taskCompletionSource) {
        this.a = vfcVar;
        this.b = taskCompletionSource;
    }

    @Override // g3b
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // g3b
    public final boolean b(ib0 ib0Var) {
        if (ib0Var.b == 4 && !this.a.a(ib0Var)) {
            String str = ib0Var.c;
            if (str != null) {
                this.b.setResult(new za0(ib0Var.e, ib0Var.f, str));
                return true;
            }
            w3d.j("Null token");
        }
        return false;
    }
}
