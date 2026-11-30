// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f22 implements fd, m22, fw4 {
    public final /* synthetic */ o22 a;

    public /* synthetic */ f22(o22 o22Var) {
        this.a = o22Var;
    }

    @Override // m22
    public final void d(boolean z) {
        o22 o22Var = this.a;
        if (o22Var.O()) {
            return;
        }
        o22Var.K.d(0.0f);
    }

    @Override // fw4
    public final Object k(Object obj) {
        return Boolean.valueOf(this.a.b.o3.getKeyboardHeight() >= hl.M(20.0f));
    }

    @Override // fd
    public final void u(id idVar, int i) {
        this.a.b.dismiss();
    }
}
