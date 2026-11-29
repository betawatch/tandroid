// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s7a b;

    public /* synthetic */ j7a(s7a s7aVar, byte b) {
        this.a = b;
        this.b = s7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s7a s7aVar = this.b;
        switch (b) {
            case 0:
                s7aVar.b1(false);
                break;
            case 1:
                s7aVar.b1(true);
                break;
            case 2:
                sxa sxaVar = new sxa(s7aVar.getContext(), s7aVar.T1, s7aVar.U1, s7aVar.J0, null);
                long j = s7aVar.X1.id;
                String str = s7aVar.a2;
                sxaVar.l3 = true;
                e0b.v(sxaVar.a, false).H(j, new xt9(sxaVar, str, (byte) 9));
                break;
            case 3:
                e00.c1(s7aVar.J0, s7aVar.getContext(), s7aVar.X1);
                break;
            case 4:
                new y1b(s7aVar.getContext(), s7aVar.J0).show();
                break;
            default:
                s7aVar.dismiss();
                break;
        }
    }
}
