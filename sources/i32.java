// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
