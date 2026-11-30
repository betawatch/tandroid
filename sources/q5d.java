// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q5d implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q5d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                s5d s5dVar = (s5d) obj2;
                if (((ty5) obj) == ty5.d && ((b = s5dVar.s) == 2 || b == 3)) {
                    s5dVar.s = (byte) 1;
                }
                s5dVar.h.run();
                break;
            default:
                ((xf3) obj2).l0(true);
                break;
        }
    }
}
