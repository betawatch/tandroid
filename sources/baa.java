// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class baa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kaa b;

    public /* synthetic */ baa(kaa kaaVar, byte b) {
        this.a = b;
        this.b = kaaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kaa kaaVar = this.b;
        switch (b) {
            case 0:
                kaaVar.V0(false);
                break;
            case 1:
                kaaVar.V0(true);
                break;
            case 2:
                p0b p0bVar = new p0b(kaaVar.getContext(), kaaVar.P1, kaaVar.Q1, kaaVar.H0, null);
                long j = kaaVar.T1.id;
                String str = kaaVar.W1;
                p0bVar.h3 = true;
                b3b.v(p0bVar.a, false).H(j, new ow9(p0bVar, str, (byte) 9));
                break;
            case 3:
                d00.W0(kaaVar.H0, kaaVar.getContext(), kaaVar.T1);
                break;
            case 4:
                new v4b(kaaVar.getContext(), kaaVar.H0).show();
                break;
            default:
                kaaVar.dismiss();
                break;
        }
    }
}
