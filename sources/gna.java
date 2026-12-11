// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ypa b;
    public final /* synthetic */ int c;

    public /* synthetic */ gna(ypa ypaVar, int i, byte b) {
        this.a = b;
        this.b = ypaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ypa ypaVar = this.b;
        switch (b) {
            case 0:
                ypaVar.h.scrollBy(0, i);
                break;
            case 1:
                ypaVar.h.scrollBy(0, i);
                break;
            default:
                ypaVar.h.scrollBy(0, i);
                break;
        }
    }
}
