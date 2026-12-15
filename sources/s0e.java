// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class s0e extends u2f {
    public final /* synthetic */ TaskCompletionSource b;
    public final /* synthetic */ a2e c;

    public s0e(TaskCompletionSource taskCompletionSource, a2e a2eVar) {
        this.b = taskCompletionSource;
        this.c = a2eVar;
    }

    @Override // a8f
    public final void t(rle rleVar) {
        hbf.a(rleVar.a, null, this.b);
    }

    @Override // a8f
    public final void zze() {
        this.c.T();
    }
}
