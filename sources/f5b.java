// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v5b b;

    public /* synthetic */ f5b(v5b v5bVar, byte b) {
        this.a = b;
        this.b = v5bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v5b v5bVar = this.b;
        switch (b) {
            case 0:
                v5bVar.J1 = true;
                v5bVar.z0(null);
                ol.e3(new f5b(v5bVar, (byte) 1), 240L);
                break;
            case 1:
                v5bVar.dismiss();
                break;
            default:
                k5b k5bVar = v5bVar.o1;
                k5bVar.G = false;
                k5bVar.invalidate();
                break;
        }
    }
}
