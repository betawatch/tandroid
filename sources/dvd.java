// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class dvd extends g4c {
    public final /* synthetic */ f4c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dvd(f4c f4cVar, pg4[] pg4VarArr, boolean z, int i) {
        super(pg4VarArr, z, i);
        this.d = f4cVar;
    }

    @Override // g4c
    public final void c(yb5 yb5Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(yb5Var, taskCompletionSource);
    }
}
