// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz b;

    public /* synthetic */ t3a(pz pzVar, byte b) {
        this.a = b;
        this.b = pzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pz pzVar = this.b;
        switch (b) {
            case 0:
                hm.E3(((x2a) pzVar.g2).h);
                break;
            default:
                pzVar.requestFocus();
                break;
        }
    }
}
