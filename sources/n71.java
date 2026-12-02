// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ eu c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ o71 e;

    public /* synthetic */ n71(boolean[] zArr, eu euVar, long[] jArr, o71 o71Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = euVar;
        this.d = jArr;
        this.e = o71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ol.d3(new n71(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                long j = jArr[0];
                o71 o71Var = this.e;
                if (j <= 0) {
                    o71Var.dismiss();
                    break;
                } else {
                    ol.e3(new ss0(o71Var, (byte) 15), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
