// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t5d implements sv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y5d b;

    public /* synthetic */ t5d(y5d y5dVar, byte b) {
        this.a = b;
        this.b = y5dVar;
    }

    @Override // sv3
    public final void a(l1b l1bVar, float f, float f2) {
        byte b = this.a;
        y5d y5dVar = this.b;
        switch (b) {
            case 0:
                y5dVar.c.setScaleX(f);
                y5dVar.c.setScaleY(f);
                break;
            default:
                y5dVar.Q = f2;
                break;
        }
    }
}
