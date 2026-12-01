// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c5b b;

    public /* synthetic */ m4b(c5b c5bVar, byte b) {
        this.a = b;
        this.b = c5bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c5b c5bVar = this.b;
        switch (b) {
            case 0:
                c5bVar.J1 = true;
                c5bVar.z0(null);
                gl.e3(new m4b(c5bVar, (byte) 1), 240L);
                break;
            case 1:
                c5bVar.dismiss();
                break;
            default:
                r4b r4bVar = c5bVar.o1;
                r4bVar.G = false;
                r4bVar.invalidate();
                break;
        }
    }
}
