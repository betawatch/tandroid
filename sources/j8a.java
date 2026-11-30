// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8a b;

    public /* synthetic */ j8a(s8a s8aVar, byte b) {
        this.a = b;
        this.b = s8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s8a s8aVar = this.b;
        switch (b) {
            case 0:
                s8aVar.b1(false);
                break;
            case 1:
                s8aVar.b1(true);
                break;
            case 2:
                sya syaVar = new sya(s8aVar.getContext(), s8aVar.T1, s8aVar.U1, s8aVar.J0, null);
                long j = s8aVar.X1.id;
                String str = s8aVar.a2;
                syaVar.l3 = true;
                e1b.v(syaVar.a, false).H(j, new wu9(syaVar, str, (byte) 9));
                break;
            case 3:
                ez.c1(s8aVar.J0, s8aVar.getContext(), s8aVar.X1);
                break;
            case 4:
                new y2b(s8aVar.getContext(), s8aVar.J0).show();
                break;
            default:
                s8aVar.dismiss();
                break;
        }
    }
}
