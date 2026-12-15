// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jhd implements ye0 {
    public final /* synthetic */ i65 a;

    public jhd(i65 i65Var) {
        this.a = i65Var;
    }

    @Override // ye0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        ai9 ai9Var = this.a.y;
        ai9Var.sendMessage(ai9Var.obtainMessage(1, valueOf));
    }
}
