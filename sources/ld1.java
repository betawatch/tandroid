// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ld1 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ilb b;

    public /* synthetic */ ld1(ilb ilbVar, byte b) {
        this.a = b;
        this.b = ilbVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        ilb ilbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ilbVar.setPeriod(num.intValue());
                ubf ubfVar = ilbVar.E1;
                if (ubfVar != null) {
                    ubfVar.a(num);
                    break;
                }
                break;
            default:
                ubf ubfVar2 = ilbVar.F1;
                if (ubfVar2 != null) {
                    ubfVar2.a(num);
                    break;
                }
                break;
        }
    }
}
