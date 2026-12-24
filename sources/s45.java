// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class s45 implements ckb {
    public final oyc a;
    public final TaskCompletionSource b;

    public s45(oyc oycVar, TaskCompletionSource taskCompletionSource) {
        this.a = oycVar;
        this.b = taskCompletionSource;
    }

    @Override // ckb
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // ckb
    public final boolean b(cd0 cd0Var) {
        if (cd0Var.b == 4 && !this.a.a(cd0Var)) {
            String str = cd0Var.c;
            if (str != null) {
                this.b.setResult(new tc0(cd0Var.e, cd0Var.f, str));
                return true;
            }
            uod.j("Null token");
        }
        return false;
    }
}
