// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y3b b;

    public /* synthetic */ i3b(y3b y3bVar, byte b) {
        this.a = b;
        this.b = y3bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y3b y3bVar = this.b;
        switch (b) {
            case 0:
                y3bVar.N1 = true;
                y3bVar.F0(null);
                hl.e3(new i3b(y3bVar, (byte) 1), 240L);
                break;
            case 1:
                y3bVar.dismiss();
                break;
            default:
                n3b n3bVar = y3bVar.s1;
                n3bVar.G = false;
                n3bVar.invalidate();
                break;
        }
    }
}
