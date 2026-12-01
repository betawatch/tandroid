// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jc1 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kgb b;

    public /* synthetic */ jc1(kgb kgbVar, byte b) {
        this.a = b;
        this.b = kgbVar;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        kgb kgbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                kgbVar.setPeriod(num.intValue());
                shc shcVar = kgbVar.B1;
                if (shcVar != null) {
                    shcVar.a(num);
                    break;
                }
                break;
            default:
                shc shcVar2 = kgbVar.C1;
                if (shcVar2 != null) {
                    shcVar2.a(num);
                    break;
                }
                break;
        }
    }
}
