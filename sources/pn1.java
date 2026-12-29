// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l4a b;

    public /* synthetic */ pn1(l4a l4aVar, byte b) {
        this.a = b;
        this.b = l4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l4a l4aVar = this.b;
        switch (b) {
            case 0:
                if (!l4aVar.Q) {
                    l4aVar.Q = true;
                    l4aVar.a(new pn1(l4aVar, (byte) 2), false);
                    l4aVar.s.invalidate();
                    break;
                }
                break;
            case 1:
                l4aVar.dismiss();
                break;
            case 2:
                l4aVar.getClass();
                nm.h3(new pn1(l4aVar, (byte) 4));
                break;
            case 3:
                nm.h3(new pn1(l4aVar, (byte) 5));
                break;
            case 4:
                l4aVar.c();
                break;
            default:
                l4aVar.b();
                break;
        }
    }
}
