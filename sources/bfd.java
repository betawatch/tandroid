// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bfd extends tp2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ vp2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bfd(vp2 vp2Var, byte b) {
        super(vp2Var, (byte) 0);
        this.f = b;
        this.h = vp2Var;
    }

    @Override // tp2
    public final Object b(int i) {
        byte b = this.f;
        vp2 vp2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = vp2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new sgd(vp2Var, i);
            default:
                Object[] objArr2 = vp2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
