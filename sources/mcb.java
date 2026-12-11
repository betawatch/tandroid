// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ adb b;

    public /* synthetic */ mcb(adb adbVar, byte b) {
        this.a = b;
        this.b = adbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        adb adbVar = this.b;
        switch (b) {
            case 0:
                adbVar.j1.f();
                break;
            case 1:
                adbVar.j1.f();
                break;
            case 2:
                adbVar.dismiss();
                rx6.d0(adbVar.a).i2(adbVar.getContext(), adbVar.I1, 1, adbVar.B1, false, false);
                break;
            case 3:
                li7.s1(adbVar.a).I3("stickers", adbVar.B1, 1, null);
                break;
            default:
                adbVar.dismiss();
                rx6.d0(adbVar.a).i2(adbVar.getContext(), adbVar.I1, 1, adbVar.B1, false, false);
                break;
        }
    }
}
