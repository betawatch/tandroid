// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class lz4 implements jab {
    public final dnc a;
    public final TaskCompletionSource b;

    public lz4(dnc dncVar, TaskCompletionSource taskCompletionSource) {
        this.a = dncVar;
        this.b = taskCompletionSource;
    }

    @Override // jab
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // jab
    public final boolean b(rb0 rb0Var) {
        if (rb0Var.b == 4 && !this.a.a(rb0Var)) {
            String str = rb0Var.c;
            if (str != null) {
                this.b.setResult(new ib0(rb0Var.e, rb0Var.f, str));
                return true;
            }
            zad.f("Null token");
        }
        return false;
    }
}
