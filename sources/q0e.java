// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class q0e extends s2f {
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ y1e c;

    public q0e(TaskCompletionSource taskCompletionSource, y1e y1eVar) {
        this.b = taskCompletionSource;
        this.c = y1eVar;
    }

    @Override // y7f
    public final void t(ple pleVar) {
        fbf.a(pleVar.a, null, this.b);
    }

    @Override // y7f
    public final void zze() {
        this.c.T();
    }
}
