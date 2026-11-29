// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tia implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zla b;

    public /* synthetic */ tia(zla zlaVar, byte b) {
        this.a = b;
        this.b = zlaVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        naa naaVar;
        byte b = this.a;
        zla zlaVar = this.b;
        t8b t8bVar = (t8b) obj;
        switch (b) {
            case 0:
                zlaVar.getClass();
                naaVar = new naa(zlaVar, t8bVar, (byte) 6);
                break;
            default:
                int[] iArr = zla.t2;
                naaVar = new naa(zlaVar, t8bVar, (byte) 6);
                break;
        }
        hm.d3(naaVar, 100L);
    }
}
