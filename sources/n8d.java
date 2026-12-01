// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
