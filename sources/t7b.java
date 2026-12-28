// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class t7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j8b b;

    public /* synthetic */ t7b(j8b j8bVar, byte b) {
        this.a = b;
        this.b = j8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j8b j8bVar = this.b;
        switch (b) {
            case 0:
                j8bVar.M1 = true;
                j8bVar.A0(null);
                nm.i3(new t7b(j8bVar, (byte) 1), 240L);
                break;
            case 1:
                j8bVar.dismiss();
                break;
            default:
                y7b y7bVar = j8bVar.r1;
                y7bVar.J = false;
                y7bVar.invalidate();
                break;
        }
    }
}
