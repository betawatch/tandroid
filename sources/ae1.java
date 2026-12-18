// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ae1 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ htb b;

    public /* synthetic */ ae1(htb htbVar, byte b) {
        this.a = b;
        this.b = htbVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        htb htbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                htbVar.setPeriod(num.intValue());
                yvc yvcVar = htbVar.E1;
                if (yvcVar != null) {
                    yvcVar.a(num);
                    break;
                }
                break;
            default:
                yvc yvcVar2 = htbVar.F1;
                if (yvcVar2 != null) {
                    yvcVar2.a(num);
                    break;
                }
                break;
        }
    }
}
