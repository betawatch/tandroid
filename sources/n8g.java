// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class n8g extends uhe {
    public final /* synthetic */ the d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8g(the theVar, tc4[] tc4VarArr, boolean z, int i) {
        super(tc4VarArr, z, i);
        this.d = theVar;
    }

    @Override // uhe
    public final void c(q75 q75Var, TaskCompletionSource taskCompletionSource) {
        this.d.a.accept(q75Var, taskCompletionSource);
    }
}
