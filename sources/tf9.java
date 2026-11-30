// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wf9 b;

    public /* synthetic */ tf9(wf9 wf9Var, byte b) {
        this.a = b;
        this.b = wf9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wf9 wf9Var = this.b;
        switch (b) {
            case 0:
                wf9Var.Z0();
                break;
            default:
                wf9Var.d2.O(true);
                gl.e3(new tf9(wf9Var, (byte) 0), 150L);
                break;
        }
    }
}
