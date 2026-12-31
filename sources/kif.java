// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kif implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qif b;

    public /* synthetic */ kif(qif qifVar, byte b) {
        this.a = b;
        this.b = qifVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        qif qifVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                qifVar.dismiss();
                break;
            default:
                qifVar.h2 = (String) obj;
                o6a o6aVar = qifVar.o2;
                pm.r(o6aVar);
                pm.i3(o6aVar, 350L);
                break;
        }
    }
}
