// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m8d implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m8d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                o8d o8dVar = (o8d) obj2;
                if (((u06) obj) == u06.d && ((b = o8dVar.s) == 2 || b == 3)) {
                    o8dVar.s = (byte) 1;
                }
                o8dVar.h.run();
                break;
            default:
                ((tg3) obj2).l0(true);
                break;
        }
    }
}
