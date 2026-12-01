// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w9a b;

    public /* synthetic */ n9a(w9a w9aVar, byte b) {
        this.a = b;
        this.b = w9aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w9a w9aVar = this.b;
        switch (b) {
            case 0:
                w9aVar.V0(false);
                break;
            case 1:
                w9aVar.V0(true);
                break;
            case 2:
                xza xzaVar = new xza(w9aVar.getContext(), w9aVar.P1, w9aVar.Q1, w9aVar.H0, null);
                long j = w9aVar.T1.id;
                String str = w9aVar.W1;
                xzaVar.h3 = true;
                j2b.v(xzaVar.a, false).H(j, new zv9(xzaVar, str, (byte) 9));
                break;
            case 3:
                qz.W0(w9aVar.H0, w9aVar.getContext(), w9aVar.T1);
                break;
            case 4:
                new d4b(w9aVar.getContext(), w9aVar.H0).show();
                break;
            default:
                w9aVar.dismiss();
                break;
        }
    }
}
