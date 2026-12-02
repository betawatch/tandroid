// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m9d implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m9d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                o9d o9dVar = (o9d) obj2;
                if (((o16) obj) == o16.d && ((b = o9dVar.s) == 2 || b == 3)) {
                    o9dVar.s = (byte) 1;
                }
                o9dVar.h.run();
                break;
            default:
                ((mh3) obj2).m0(true);
                break;
        }
    }
}
