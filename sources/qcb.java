// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fdb b;

    public /* synthetic */ qcb(fdb fdbVar, byte b) {
        this.a = b;
        this.b = fdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fdb fdbVar = this.b;
        switch (b) {
            case 0:
                fdbVar.j1.f();
                break;
            case 1:
                fdbVar.j1.f();
                break;
            case 2:
                fdbVar.dismiss();
                dy6.d0(fdbVar.a).i2(fdbVar.getContext(), fdbVar.I1, 1, fdbVar.B1, false, false);
                break;
            case 3:
                xi7.s1(fdbVar.a).I3("stickers", fdbVar.B1, 1, null);
                break;
            default:
                fdbVar.dismiss();
                dy6.d0(fdbVar.a).i2(fdbVar.getContext(), fdbVar.I1, 1, fdbVar.B1, false, false);
                break;
        }
    }
}
