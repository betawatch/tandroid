// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ st c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ r61 e;

    public /* synthetic */ q61(boolean[] zArr, st stVar, long[] jArr, r61 r61Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = stVar;
        this.d = jArr;
        this.e = r61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gl.d3(new q61(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                long j = jArr[0];
                r61 r61Var = this.e;
                if (j <= 0) {
                    r61Var.dismiss();
                    break;
                } else {
                    gl.e3(new fv0(r61Var, (byte) 13), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
