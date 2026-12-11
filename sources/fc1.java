// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class fc1 implements tv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fc1(kp7 kp7Var, jp7 jp7Var) {
        this.a = (byte) 1;
        this.b = kp7Var;
    }

    @Override // tv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((a2) obj4).invoke((Throwable) obj);
                break;
            case 1:
                kp7 kp7Var = (kp7) obj4;
                kp7.h.set(kp7Var, null);
                kp7Var.f(null);
                break;
            default:
                ((bca) obj4).b();
                break;
        }
        return mhcVar;
    }

    public /* synthetic */ fc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
