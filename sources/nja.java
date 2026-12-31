// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nja implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tla b;

    public /* synthetic */ nja(tla tlaVar, byte b) {
        this.a = b;
        this.b = tlaVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        s2a s2aVar;
        byte b = this.a;
        tla tlaVar = this.b;
        m8b m8bVar = (m8b) obj;
        switch (b) {
            case 0:
                tlaVar.getClass();
                s2aVar = new s2a(tlaVar, m8bVar, (byte) 17);
                break;
            default:
                int[] iArr = tla.i2;
                s2aVar = new s2a(tlaVar, m8bVar, (byte) 17);
                break;
        }
        pm.i3(s2aVar, 100L);
    }
}
