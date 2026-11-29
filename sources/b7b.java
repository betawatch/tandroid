// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p7b b;

    public /* synthetic */ b7b(p7b p7bVar, byte b) {
        this.a = b;
        this.b = p7bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p7b p7bVar = this.b;
        switch (b) {
            case 0:
                p7bVar.n1.f();
                break;
            case 1:
                p7bVar.n1.f();
                break;
            case 2:
                p7bVar.dismiss();
                iu6.d0(p7bVar.a).i2(p7bVar.getContext(), p7bVar.M1, 1, p7bVar.F1, false, false);
                break;
            case 3:
                ye7.t1(p7bVar.a).I3("stickers", p7bVar.F1, 1, null);
                break;
            default:
                p7bVar.dismiss();
                iu6.d0(p7bVar.a).i2(p7bVar.getContext(), p7bVar.M1, 1, p7bVar.F1, false, false);
                break;
        }
    }
}
