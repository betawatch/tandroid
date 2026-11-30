// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l7a b;

    public /* synthetic */ c7a(l7a l7aVar, byte b) {
        this.a = b;
        this.b = l7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l7a l7aVar = this.b;
        switch (b) {
            case 0:
                l7aVar.b1(false);
                break;
            case 1:
                l7aVar.b1(true);
                break;
            case 2:
                kxa kxaVar = new kxa(l7aVar.getContext(), l7aVar.T1, l7aVar.U1, l7aVar.J0, null);
                long j = l7aVar.X1.id;
                String str = l7aVar.a2;
                kxaVar.l3 = true;
                wza.v(kxaVar.a, false).H(j, new tw9(kxaVar, str, (byte) 8));
                break;
            case 3:
                ez.c1(l7aVar.J0, l7aVar.getContext(), l7aVar.X1);
                break;
            case 4:
                new s1b(l7aVar.getContext(), l7aVar.J0).show();
                break;
            default:
                l7aVar.dismiss();
                break;
        }
    }
}
