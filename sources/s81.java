// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s81 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ gfa c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ t81 e;

    public /* synthetic */ s81(boolean[] zArr, gfa gfaVar, long[] jArr, t81 t81Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = gfaVar;
        this.d = jArr;
        this.e = t81Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cm.f3(new s81(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                long j = jArr[0];
                t81 t81Var = this.e;
                if (j <= 0) {
                    t81Var.dismiss();
                    break;
                } else {
                    cm.g3(new rt0(t81Var, (byte) 15), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
