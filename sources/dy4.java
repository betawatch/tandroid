// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class dy4 implements e6b {
    public final uic a;
    public final TaskCompletionSource b;

    public dy4(uic uicVar, TaskCompletionSource taskCompletionSource) {
        this.a = uicVar;
        this.b = taskCompletionSource;
    }

    @Override // e6b
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // e6b
    public final boolean b(fb0 fb0Var) {
        if (fb0Var.b == 4 && !this.a.a(fb0Var)) {
            String str = fb0Var.c;
            if (str != null) {
                this.b.setResult(new wa0(fb0Var.e, fb0Var.f, str));
                return true;
            }
            h7d.j("Null token");
        }
        return false;
    }
}
