// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jef extends lnd {
    public final /* synthetic */ knd d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jef(knd kndVar, ig4[] ig4VarArr, boolean z, int i) {
        super(ig4VarArr, z, i);
        this.d = kndVar;
    }

    @Override // lnd
    public final void c(sb5 sb5Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(sb5Var, taskCompletionSource);
    }
}
