// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class scd extends apb {
    public final /* synthetic */ zob d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public scd(zob zobVar, ha4[] ha4VarArr, boolean z, int i) {
        super(ha4VarArr, z, i);
        this.d = zobVar;
    }

    @Override // apb
    public final void c(t25 t25Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(t25Var, taskCompletionSource);
    }
}
