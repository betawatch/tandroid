// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d5b b;

    public /* synthetic */ n4b(d5b d5bVar, byte b) {
        this.a = b;
        this.b = d5bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d5b d5bVar = this.b;
        switch (b) {
            case 0:
                d5bVar.J1 = true;
                d5bVar.z0(null);
                gl.e3(new n4b(d5bVar, (byte) 1), 240L);
                break;
            case 1:
                d5bVar.dismiss();
                break;
            default:
                s4b s4bVar = d5bVar.o1;
                s4bVar.G = false;
                s4bVar.invalidate();
                break;
        }
    }
}
