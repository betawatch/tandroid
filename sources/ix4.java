// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ix4 implements l5b {
    public final zhc a;
    public final TaskCompletionSource b;

    public ix4(zhc zhcVar, TaskCompletionSource taskCompletionSource) {
        this.a = zhcVar;
        this.b = taskCompletionSource;
    }

    @Override // l5b
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // l5b
    public final boolean b(sa0 sa0Var) {
        if (sa0Var.b == 4 && !this.a.a(sa0Var)) {
            String str = sa0Var.c;
            if (str != null) {
                this.b.setResult(new ja0(sa0Var.e, sa0Var.f, str));
                return true;
            }
            u5d.j("Null token");
        }
        return false;
    }
}
