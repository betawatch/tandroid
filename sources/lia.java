// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lia implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sla b;

    public /* synthetic */ lia(sla slaVar, byte b) {
        this.a = b;
        this.b = slaVar;
    }

    @Override // gfc
    public final void a(Object obj) {
        x9a x9aVar;
        byte b = this.a;
        sla slaVar = this.b;
        m8b m8bVar = (m8b) obj;
        switch (b) {
            case 0:
                slaVar.getClass();
                x9aVar = new x9a(slaVar, m8bVar, (byte) 8);
                break;
            default:
                int[] iArr = sla.t2;
                x9aVar = new x9a(slaVar, m8bVar, (byte) 8);
                break;
        }
        gl.e3(x9aVar, 100L);
    }
}
