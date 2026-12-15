// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class o0e extends q2f {
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ w1e c;

    public o0e(TaskCompletionSource taskCompletionSource, w1e w1eVar) {
        this.b = taskCompletionSource;
        this.c = w1eVar;
    }

    @Override // w7f
    public final void t(nle nleVar) {
        dbf.a(nleVar.a, null, this.b);
    }

    @Override // w7f
    public final void zze() {
        this.c.T();
    }
}
