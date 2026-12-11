// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rbd implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rbd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                tbd tbdVar = (tbd) obj2;
                if (((g36) obj) == g36.d && ((b = tbdVar.s) == 2 || b == 3)) {
                    tbdVar.s = (byte) 1;
                }
                tbdVar.h.run();
                break;
            default:
                ((xh3) obj2).k0(true);
                break;
        }
    }
}
