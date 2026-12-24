// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class b55 implements ckb {
    public final TaskCompletionSource a;

    public b55(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // ckb
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // ckb
    public final boolean b(cd0 cd0Var) {
        int i = cd0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(cd0Var.a);
        return true;
    }
}
