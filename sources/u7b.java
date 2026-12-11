// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k8b b;

    public /* synthetic */ u7b(k8b k8bVar, byte b) {
        this.a = b;
        this.b = k8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k8b k8bVar = this.b;
        switch (b) {
            case 0:
                k8bVar.J1 = true;
                k8bVar.z0(null);
                am.g3(new u7b(k8bVar, (byte) 1), 240L);
                break;
            case 1:
                k8bVar.dismiss();
                break;
            default:
                z7b z7bVar = k8bVar.o1;
                z7bVar.G = false;
                z7bVar.invalidate();
                break;
        }
    }
}
