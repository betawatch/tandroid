// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p8b b;

    public /* synthetic */ a8b(p8b p8bVar, byte b) {
        this.a = b;
        this.b = p8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p8b p8bVar = this.b;
        switch (b) {
            case 0:
                p8bVar.n1.f();
                break;
            case 1:
                p8bVar.n1.f();
                break;
            case 2:
                p8bVar.dismiss();
                qu6.d0(p8bVar.a).i2(p8bVar.getContext(), p8bVar.M1, 1, p8bVar.F1, false, false);
                break;
            case 3:
                ef7.s1(p8bVar.a).H3("stickers", p8bVar.F1, 1, null);
                break;
            default:
                p8bVar.dismiss();
                qu6.d0(p8bVar.a).i2(p8bVar.getContext(), p8bVar.M1, 1, p8bVar.F1, false, false);
                break;
        }
    }
}
