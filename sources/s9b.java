// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t9b b;

    public /* synthetic */ s9b(t9b t9bVar, byte b) {
        this.a = b;
        this.b = t9bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t9b t9bVar = this.b;
        switch (b) {
            case 0:
                u9b u9bVar = t9bVar.v;
                u9bVar.s = 0;
                u9bVar.requestLayout();
                v9b v9bVar = u9bVar.L;
                v9bVar.L(v9bVar.getWidth(), v9bVar.getHeight());
                v9bVar.requestLayout();
                break;
            case 1:
                u9b u9bVar2 = t9bVar.v;
                u9bVar2.s = 0;
                u9bVar2.requestLayout();
                v9b v9bVar2 = u9bVar2.L;
                v9bVar2.L(v9bVar2.getWidth(), v9bVar2.getHeight());
                v9bVar2.requestLayout();
                break;
            case 2:
                t9bVar.v.post(new s9b(t9bVar, (byte) 3));
                break;
            default:
                t9bVar.v.y = true;
                break;
        }
    }
}
