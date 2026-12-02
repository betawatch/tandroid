// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n8d implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n8d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                p8d p8dVar = (p8d) obj2;
                if (((t06) obj) == t06.d && ((b = p8dVar.s) == 2 || b == 3)) {
                    p8dVar.s = (byte) 1;
                }
                p8dVar.h.run();
                break;
            default:
                ((tg3) obj2).l0(true);
                break;
        }
    }
}
