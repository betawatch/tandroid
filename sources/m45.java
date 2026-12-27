// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m45 implements wib {
    public final ige a;
    public final TaskCompletionSource b;

    public m45(ige igeVar, TaskCompletionSource taskCompletionSource) {
        this.a = igeVar;
        this.b = taskCompletionSource;
    }

    @Override // wib
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // wib
    public final boolean b(ad0 ad0Var) {
        if (ad0Var.b == 4 && !this.a.a(ad0Var)) {
            String str = ad0Var.c;
            if (str != null) {
                this.b.setResult(new rc0(ad0Var.e, ad0Var.f, str));
                return true;
            }
            j9f.i("Null token");
        }
        return false;
    }
}
