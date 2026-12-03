// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class caa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ laa b;

    public /* synthetic */ caa(laa laaVar, byte b) {
        this.a = b;
        this.b = laaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        laa laaVar = this.b;
        switch (b) {
            case 0:
                laaVar.V0(false);
                break;
            case 1:
                laaVar.V0(true);
                break;
            case 2:
                q0b q0bVar = new q0b(laaVar.getContext(), laaVar.P1, laaVar.Q1, laaVar.H0, null);
                long j = laaVar.T1.id;
                String str = laaVar.W1;
                q0bVar.h3 = true;
                c3b.v(q0bVar.a, false).H(j, new pw9(q0bVar, str, (byte) 9));
                break;
            case 3:
                e00.W0(laaVar.H0, laaVar.getContext(), laaVar.T1);
                break;
            case 4:
                new w4b(laaVar.getContext(), laaVar.H0).show();
                break;
            default:
                laaVar.dismiss();
                break;
        }
    }
}
