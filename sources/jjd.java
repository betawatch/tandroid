// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class jjd extends ir2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ kr2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jjd(kr2 kr2Var, byte b) {
        super(kr2Var, (byte) 0);
        this.f = b;
        this.h = kr2Var;
    }

    @Override // ir2
    public final Object b(int i) {
        byte b = this.f;
        kr2 kr2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = kr2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new bld(kr2Var, i);
            default:
                Object[] objArr2 = kr2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
