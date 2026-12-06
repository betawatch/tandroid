// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class nza implements td {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m2b b;

    public /* synthetic */ nza(m2b m2bVar, byte b) {
        this.a = b;
        this.b = m2bVar;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                m2bVar.S1();
                break;
            case 1:
                wyc.O0(m2bVar.a, m2bVar.H0, m2bVar.getContext());
                break;
            default:
                m2bVar.S1();
                break;
        }
    }
}
