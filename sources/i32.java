// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i32 implements md, p32, wx4 {
    public final /* synthetic */ r32 a;

    public /* synthetic */ i32(r32 r32Var) {
        this.a = r32Var;
    }

    @Override // p32
    public final void c(boolean z) {
        r32 r32Var = this.a;
        if (r32Var.c0()) {
            return;
        }
        r32Var.U.d(0.0f);
    }

    @Override // wx4
    public final Object j(Object obj) {
        return Boolean.valueOf(this.a.d.y2.getKeyboardHeight() >= ol.M(20.0f));
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        this.a.d.dismiss();
    }
}
