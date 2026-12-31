// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class egg extends xqe {
    public final /* synthetic */ wqe d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public egg(wqe wqeVar, sa4[] sa4VarArr, boolean z, int i) {
        super(sa4VarArr, z, i);
        this.d = wqeVar;
    }

    @Override // xqe
    public final void c(w45 w45Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(w45Var, taskCompletionSource);
    }
}
