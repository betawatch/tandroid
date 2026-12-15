// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class did extends eub {
    public final /* synthetic */ dub d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public did(dub dubVar, yb4[] yb4VarArr, boolean z, int i) {
        super(yb4VarArr, z, i);
        this.d = dubVar;
    }

    @Override // eub
    public final void c(b65 b65Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(b65Var, taskCompletionSource);
    }
}
