// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x9b b;

    public /* synthetic */ h9b(x9b x9bVar, byte b) {
        this.a = b;
        this.b = x9bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x9b x9bVar = this.b;
        switch (b) {
            case 0:
                x9bVar.J1 = true;
                x9bVar.z0(null);
                bm.g3(new h9b(x9bVar, (byte) 1), 240L);
                break;
            case 1:
                x9bVar.dismiss();
                break;
            default:
                m9b m9bVar = x9bVar.o1;
                m9bVar.G = false;
                m9bVar.invalidate();
                break;
        }
    }
}
