// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f22 implements ed, m22, kv4 {
    public final /* synthetic */ o22 a;

    public /* synthetic */ f22(o22 o22Var) {
        this.a = o22Var;
    }

    @Override // m22
    public final void e(boolean z) {
        o22 o22Var = this.a;
        if (o22Var.O()) {
            return;
        }
        o22Var.K.d(0.0f);
    }

    @Override // kv4
    public final Object j(Object obj) {
        return Boolean.valueOf(this.a.b.o3.getKeyboardHeight() >= gl.M(20.0f));
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        this.a.b.dismiss();
    }
}
