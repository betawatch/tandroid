// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qsd extends f2c {
    public final /* synthetic */ e2c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qsd(e2c e2cVar, lf4[] lf4VarArr, boolean z, int i) {
        super(lf4VarArr, z, i);
        this.d = e2cVar;
    }

    @Override // f2c
    public final void c(oa5 oa5Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(oa5Var, taskCompletionSource);
    }
}
