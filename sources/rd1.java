// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class rd1 implements l15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rd1(ex7 ex7Var, dx7 dx7Var) {
        this.a = (byte) 1;
        this.b = ex7Var;
    }

    @Override // l15
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        fce fceVar = fce.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((z1) obj4).invoke((Throwable) obj);
                break;
            case 1:
                ex7 ex7Var = (ex7) obj4;
                ex7.h.set(ex7Var, null);
                ex7Var.f(null);
                break;
            default:
                ((pla) obj4).b();
                break;
        }
        return fceVar;
    }

    public /* synthetic */ rd1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
