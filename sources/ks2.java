// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ks2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qs2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ks2(qs2 qs2Var, long j, byte b) {
        this.a = b;
        this.b = qs2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        qs2 qs2Var = this.b;
        switch (b) {
            case 0:
                qs2Var.h0(j);
                break;
            default:
                qs2Var.presentFragment(yx1.na(j));
                break;
        }
    }
}
