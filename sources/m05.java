// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class m05 implements r8b {
    public final h8f a;
    public final TaskCompletionSource b;

    public m05(h8f h8fVar, TaskCompletionSource taskCompletionSource) {
        this.a = h8fVar;
        this.b = taskCompletionSource;
    }

    @Override // r8b
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // r8b
    public final boolean b(kc0 kc0Var) {
        if (kc0Var.b == 4 && !this.a.a(kc0Var)) {
            String str = kc0Var.c;
            if (str != null) {
                this.b.setResult(new bc0(kc0Var.e, kc0Var.f, str));
                return true;
            }
            i1g.h("Null token");
        }
        return false;
    }
}
