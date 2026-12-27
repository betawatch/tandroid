// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class n45 implements vjb {
    public final uhe a;
    public final TaskCompletionSource b;

    public n45(uhe uheVar, TaskCompletionSource taskCompletionSource) {
        this.a = uheVar;
        this.b = taskCompletionSource;
    }

    @Override // vjb
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // vjb
    public final boolean b(ad0 ad0Var) {
        if (ad0Var.b == 4 && !this.a.a(ad0Var)) {
            String str = ad0Var.c;
            if (str != null) {
                this.b.setResult(new rc0(ad0Var.e, ad0Var.f, str));
                return true;
            }
            yaf.i("Null token");
        }
        return false;
    }
}
