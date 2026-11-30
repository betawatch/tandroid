// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yma b;
    public final /* synthetic */ int c;

    public /* synthetic */ cja(yma ymaVar, int i, byte b) {
        this.a = b;
        this.b = ymaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yma ymaVar = this.b;
        switch (b) {
            case 0:
                ymaVar.U0(i, ymaVar.m1, ymaVar.y1);
                break;
            case 1:
                ymaVar.n1(i, false);
                break;
            case 2:
                ymaVar.o1(i);
                break;
            case 3:
                ymaVar.V0(i, ymaVar.m1, ymaVar.y1);
                break;
            default:
                ymaVar.o1(i);
                break;
        }
    }
}
