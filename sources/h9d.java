// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class h9d implements pd0 {
    public final /* synthetic */ k15 a;

    public h9d(k15 k15Var) {
        this.a = k15Var;
    }

    @Override // pd0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        jb9 jb9Var = this.a.y;
        jb9Var.sendMessage(jb9Var.obtainMessage(1, valueOf));
    }
}
