// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class my4 implements s7b {
    public final jkc a;
    public final TaskCompletionSource b;

    public my4(jkc jkcVar, TaskCompletionSource taskCompletionSource) {
        this.a = jkcVar;
        this.b = taskCompletionSource;
    }

    @Override // s7b
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // s7b
    public final boolean b(gb0 gb0Var) {
        if (gb0Var.b == 4 && !this.a.a(gb0Var)) {
            String str = gb0Var.c;
            if (str != null) {
                this.b.setResult(new xa0(gb0Var.e, gb0Var.f, str));
                return true;
            }
            b8d.i("Null token");
        }
        return false;
    }
}
