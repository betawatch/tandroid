// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux0 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n04 b;

    public /* synthetic */ ux0(n04 n04Var, byte b) {
        this.a = b;
        this.b = n04Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        n04 n04Var = this.b;
        switch (b) {
            case 0:
                an.x1(n04Var);
                an.i3((Runnable) obj, 80L);
                break;
            default:
                n04Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
