// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class jeb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ leb b;

    public /* synthetic */ jeb(leb lebVar, byte b) {
        this.a = b;
        this.b = lebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        leb lebVar = this.b;
        switch (b) {
            case 0:
                lebVar.e();
                break;
            default:
                lebVar.b();
                break;
        }
    }
}
