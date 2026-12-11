// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a2a b;

    public /* synthetic */ mn1(a2a a2aVar, byte b) {
        this.a = b;
        this.b = a2aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a2a a2aVar = this.b;
        switch (b) {
            case 0:
                if (!a2aVar.N) {
                    a2aVar.N = true;
                    a2aVar.a(new mn1(a2aVar, (byte) 2), false);
                    a2aVar.s.invalidate();
                    break;
                }
                break;
            case 1:
                a2aVar.dismiss();
                break;
            case 2:
                a2aVar.getClass();
                am.f3(new mn1(a2aVar, (byte) 4));
                break;
            case 3:
                am.f3(new mn1(a2aVar, (byte) 5));
                break;
            case 4:
                a2aVar.c();
                break;
            default:
                a2aVar.b();
                break;
        }
    }
}
