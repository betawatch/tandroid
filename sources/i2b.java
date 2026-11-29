// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y2b b;

    public /* synthetic */ i2b(y2b y2bVar, byte b) {
        this.a = b;
        this.b = y2bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y2b y2bVar = this.b;
        switch (b) {
            case 0:
                y2bVar.N1 = true;
                y2bVar.F0(null);
                hm.d3(new i2b(y2bVar, (byte) 1), 240L);
                break;
            case 1:
                y2bVar.dismiss();
                break;
            default:
                n2b n2bVar = y2bVar.s1;
                n2bVar.G = false;
                n2bVar.invalidate();
                break;
        }
    }
}
