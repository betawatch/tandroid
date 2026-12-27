// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class onb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bob b;

    public /* synthetic */ onb(bob bobVar, byte b) {
        this.a = b;
        this.b = bobVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bob bobVar = this.b;
        switch (b) {
            case 0:
                bobVar.m1.f();
                break;
            case 1:
                bobVar.m1.f();
                break;
            case 2:
                bobVar.dismiss();
                q57.e0(bobVar.a).j2(bobVar.getContext(), bobVar.L1, 1, bobVar.E1, false, false);
                break;
            case 3:
                kq7.w1(bobVar.a).O3("stickers", bobVar.E1, 1, null);
                break;
            default:
                bobVar.dismiss();
                q57.e0(bobVar.a).j2(bobVar.getContext(), bobVar.L1, 1, bobVar.E1, false, false);
                break;
        }
    }
}
