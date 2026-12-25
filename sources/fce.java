// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class fce extends fef {
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ nde c;

    public fce(TaskCompletionSource taskCompletionSource, nde ndeVar) {
        this.b = taskCompletionSource;
        this.c = ndeVar;
    }

    @Override // ljf
    public final void t(dxe dxeVar) {
        fnf.a(dxeVar.a, null, this.b);
    }

    @Override // ljf
    public final void zze() {
        this.c.T();
    }
}
