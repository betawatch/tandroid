// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class fc1 implements vv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fc1(xp7 xp7Var, wp7 wp7Var) {
        this.a = (byte) 1;
        this.b = xp7Var;
    }

    @Override // vv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        whc whcVar = whc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((a2) obj4).invoke((Throwable) obj);
                break;
            case 1:
                xp7 xp7Var = (xp7) obj4;
                xp7.h.set(xp7Var, null);
                xp7Var.f(null);
                break;
            default:
                ((ica) obj4).b();
                break;
        }
        return whcVar;
    }

    public /* synthetic */ fc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
