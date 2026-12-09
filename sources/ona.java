// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ona implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kra b;
    public final /* synthetic */ int c;

    public /* synthetic */ ona(kra kraVar, int i, byte b) {
        this.a = b;
        this.b = kraVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kra kraVar = this.b;
        switch (b) {
            case 0:
                kraVar.Y0(i, kraVar.m1, kraVar.y1);
                break;
            case 1:
                kraVar.r1(i, false);
                break;
            case 2:
                kraVar.s1(i);
                break;
            case 3:
                kraVar.Z0(i, kraVar.m1, kraVar.y1);
                break;
            default:
                kraVar.s1(i);
                break;
        }
    }
}
