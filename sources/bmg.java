// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bmg extends qp2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ sp2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bmg(sp2 sp2Var, byte b) {
        super(sp2Var, (char) 0);
        this.f = b;
        this.h = sp2Var;
    }

    @Override // qp2
    public final Object b(int i) {
        byte b = this.f;
        sp2 sp2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = sp2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new ang(sp2Var, i);
            default:
                Object[] objArr2 = sp2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
