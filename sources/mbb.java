// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zbb b;

    public /* synthetic */ mbb(zbb zbbVar, byte b) {
        this.a = b;
        this.b = zbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zbb zbbVar = this.b;
        switch (b) {
            case 0:
                zbbVar.j1.f();
                break;
            case 1:
                zbbVar.j1.f();
                break;
            case 2:
                zbbVar.dismiss();
                sw6.d0(zbbVar.a).i2(zbbVar.getContext(), zbbVar.I1, 1, zbbVar.B1, false, false);
                break;
            case 3:
                kh7.s1(zbbVar.a).I3("stickers", zbbVar.B1, 1, null);
                break;
            default:
                zbbVar.dismiss();
                sw6.d0(zbbVar.a).i2(zbbVar.getContext(), zbbVar.I1, 1, zbbVar.B1, false, false);
                break;
        }
    }
}
