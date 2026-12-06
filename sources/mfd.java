// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mfd extends orb {
    public final /* synthetic */ nrb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mfd(nrb nrbVar, eb4[] eb4VarArr, boolean z, int i) {
        super(eb4VarArr, z, i);
        this.d = nrbVar;
    }

    @Override // orb
    public final void c(c45 c45Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(c45Var, taskCompletionSource);
    }
}
