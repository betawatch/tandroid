// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dbc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vbc b;

    public /* synthetic */ dbc(vbc vbcVar, byte b) {
        this.a = b;
        this.b = vbcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vbc vbcVar = this.b;
        switch (b) {
            case 0:
                if (vbcVar.i()) {
                    vbcVar.j();
                    break;
                }
                break;
            default:
                lbc lbcVar = vbcVar.K;
                lbcVar.G1(true);
                jbc jbcVar = vbcVar.y;
                jbcVar.G1(true);
                vbcVar.N.a(true, true);
                bm.Y3(jbcVar);
                bm.Y3(lbcVar);
                break;
        }
    }
}
