// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class o36 implements tv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj8 b;

    public /* synthetic */ o36(vj8 vj8Var, byte b) {
        this.a = b;
        this.b = vj8Var;
    }

    @Override // tv2
    public final void accept(Object obj) {
        byte b = this.a;
        vj8 vj8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                vj8Var.g0(num);
                break;
            default:
                vj8Var.f0(num);
                break;
        }
    }
}
