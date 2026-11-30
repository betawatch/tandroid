// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class pbd extends unb {
    public final /* synthetic */ tnb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pbd(tnb tnbVar, l94[] l94VarArr, boolean z, int i) {
        super(l94VarArr, z, i);
        this.d = tnbVar;
    }

    @Override // unb
    public final void c(v15 v15Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(v15Var, taskCompletionSource);
    }
}
