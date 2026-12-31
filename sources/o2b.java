// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class o2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e3b b;

    public /* synthetic */ o2b(e3b e3bVar, byte b) {
        this.a = b;
        this.b = e3bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e3b e3bVar = this.b;
        switch (b) {
            case 0:
                e3bVar.M1 = true;
                e3bVar.z0(null);
                pm.i3(new o2b(e3bVar, (byte) 1), 240L);
                break;
            case 1:
                e3bVar.dismiss();
                break;
            default:
                t2b t2bVar = e3bVar.r1;
                t2bVar.J = false;
                t2bVar.invalidate();
                break;
        }
    }
}
