// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class sy4 implements b8b {
    public final qkc a;
    public final TaskCompletionSource b;

    public sy4(qkc qkcVar, TaskCompletionSource taskCompletionSource) {
        this.a = qkcVar;
        this.b = taskCompletionSource;
    }

    @Override // b8b
    public final boolean a(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // b8b
    public final boolean b(lb0 lb0Var) {
        if (lb0Var.b == 4 && !this.a.a(lb0Var)) {
            String str = lb0Var.c;
            if (str != null) {
                this.b.setResult(new cb0(lb0Var.e, lb0Var.f, str));
                return true;
            }
            i8d.i("Null token");
        }
        return false;
    }
}
