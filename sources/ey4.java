// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ey4 implements e6b {
    public final uic a;
    public final TaskCompletionSource b;

    public ey4(uic uicVar, TaskCompletionSource taskCompletionSource) {
        this.a = uicVar;
        this.b = taskCompletionSource;
    }

    @Override // e6b
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // e6b
    public final boolean b(gb0 gb0Var) {
        if (gb0Var.b == 4 && !this.a.a(gb0Var)) {
            String str = gb0Var.c;
            if (str != null) {
                this.b.setResult(new xa0(gb0Var.e, gb0Var.f, str));
                return true;
            }
            h7d.j("Null token");
        }
        return false;
    }
}
