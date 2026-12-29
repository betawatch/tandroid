// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class n05 implements kab {
    public final ybf a;
    public final TaskCompletionSource b;

    public n05(ybf ybfVar, TaskCompletionSource taskCompletionSource) {
        this.a = ybfVar;
        this.b = taskCompletionSource;
    }

    @Override // kab
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // kab
    public final boolean b(kc0 kc0Var) {
        if (kc0Var.b == 4 && !this.a.a(kc0Var)) {
            String str = kc0Var.c;
            if (str != null) {
                this.b.setResult(new bc0(kc0Var.e, kc0Var.f, str));
                return true;
            }
            i3g.j("Null token");
        }
        return false;
    }
}
