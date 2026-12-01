// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ rt c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ c71 e;

    public /* synthetic */ b71(boolean[] zArr, rt rtVar, long[] jArr, c71 c71Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = rtVar;
        this.d = jArr;
        this.e = c71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gl.d3(new b71(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                long j = jArr[0];
                c71 c71Var = this.e;
                if (j <= 0) {
                    c71Var.dismiss();
                    break;
                } else {
                    gl.e3(new gs0(c71Var, (byte) 15), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
