// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class bd1 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ajb b;

    public /* synthetic */ bd1(ajb ajbVar, byte b) {
        this.a = b;
        this.b = ajbVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        ajb ajbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ajbVar.setPeriod(num.intValue());
                mkc mkcVar = ajbVar.B1;
                if (mkcVar != null) {
                    mkcVar.a(num);
                    break;
                }
                break;
            default:
                mkc mkcVar2 = ajbVar.C1;
                if (mkcVar2 != null) {
                    mkcVar2.a(num);
                    break;
                }
                break;
        }
    }
}
