// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gr2 extends ir2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ kr2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gr2(kr2 kr2Var, byte b) {
        super(kr2Var);
        this.f = b;
        this.h = kr2Var;
    }

    @Override // ir2
    public final Object a(int i) {
        byte b = this.f;
        kr2 kr2Var = this.h;
        switch (b) {
            case 0:
                return kr2Var.g(i);
            case 1:
                return new jr2(kr2Var, i);
            default:
                return kr2Var.l(i);
        }
    }
}
