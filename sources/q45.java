// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class q45 implements djb {
    public final gxc a;
    public final TaskCompletionSource b;

    public q45(gxc gxcVar, TaskCompletionSource taskCompletionSource) {
        this.a = gxcVar;
        this.b = taskCompletionSource;
    }

    @Override // djb
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // djb
    public final boolean b(cd0 cd0Var) {
        if (cd0Var.b == 4 && !this.a.a(cd0Var)) {
            String str = cd0Var.c;
            if (str != null) {
                this.b.setResult(new tc0(cd0Var.e, cd0Var.f, str));
                return true;
            }
            pod.j("Null token");
        }
        return false;
    }
}
