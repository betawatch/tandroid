// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rxa implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t0b b;

    public /* synthetic */ rxa(t0b t0bVar, byte b) {
        this.a = b;
        this.b = t0bVar;
    }

    @Override // ege
    public final void a(Object obj) {
        oma omaVar;
        byte b = this.a;
        t0b t0bVar = this.b;
        hob hobVar = (hob) obj;
        switch (b) {
            case 0:
                t0bVar.getClass();
                omaVar = new oma(t0bVar, hobVar, (byte) 12);
                break;
            default:
                int[] iArr = t0b.i2;
                omaVar = new oma(t0bVar, hobVar, (byte) 12);
                break;
        }
        an.i3(omaVar, 100L);
    }
}
