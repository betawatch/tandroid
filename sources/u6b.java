// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i7b b;

    public /* synthetic */ u6b(i7b i7bVar, byte b) {
        this.a = b;
        this.b = i7bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i7b i7bVar = this.b;
        switch (b) {
            case 0:
                i7bVar.n1.f();
                break;
            case 1:
                i7bVar.n1.f();
                break;
            case 2:
                i7bVar.dismiss();
                ot6.d0(i7bVar.a).i2(i7bVar.getContext(), i7bVar.M1, 1, i7bVar.F1, false, false);
                break;
            case 3:
                ce7.s1(i7bVar.a).H3("stickers", i7bVar.F1, 1, null);
                break;
            default:
                i7bVar.dismiss();
                ot6.d0(i7bVar.a).i2(i7bVar.getContext(), i7bVar.M1, 1, i7bVar.F1, false, false);
                break;
        }
    }
}
