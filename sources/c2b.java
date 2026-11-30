// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s2b b;

    public /* synthetic */ c2b(s2b s2bVar, byte b) {
        this.a = b;
        this.b = s2bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s2b s2bVar = this.b;
        switch (b) {
            case 0:
                s2bVar.N1 = true;
                s2bVar.F0(null);
                gl.e3(new c2b(s2bVar, (byte) 1), 240L);
                break;
            case 1:
                s2bVar.dismiss();
                break;
            default:
                h2b h2bVar = s2bVar.s1;
                h2bVar.G = false;
                h2bVar.invalidate();
                break;
        }
    }
}
