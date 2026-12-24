// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class fc1 implements qw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fc1(or7 or7Var, nr7 nr7Var) {
        this.a = (byte) 1;
        this.b = or7Var;
    }

    @Override // qw4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        emc emcVar = emc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((a2) obj4).invoke((Throwable) obj);
                break;
            case 1:
                or7 or7Var = (or7) obj4;
                or7.h.set(or7Var, null);
                or7Var.f(null);
                break;
            default:
                ((hfa) obj4).b();
                break;
        }
        return emcVar;
    }

    public /* synthetic */ fc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
