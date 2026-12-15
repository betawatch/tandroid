// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ic1 implements jw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ic1(kq7 kq7Var, jq7 jq7Var) {
        this.a = (byte) 1;
        this.b = kq7Var;
    }

    @Override // jw4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((a2) obj4).invoke((Throwable) obj);
                break;
            case 1:
                kq7 kq7Var = (kq7) obj4;
                kq7.h.set(kq7Var, null);
                kq7Var.f(null);
                break;
            default:
                ((jda) obj4).b();
                break;
        }
        return ojcVar;
    }

    public /* synthetic */ ic1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
