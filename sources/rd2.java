// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ rd2(zd2 zd2Var, long j, byte b) {
        this.a = b;
        this.b = zd2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        zd2 zd2Var = this.b;
        switch (b) {
            case 0:
                zd2Var.n = j;
                zd2Var.r = true;
                zd2Var.c0();
                break;
            default:
                zd2Var.h0(j);
                break;
        }
    }
}
