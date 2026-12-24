// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ wga c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ t91 e;

    public /* synthetic */ s91(boolean[] zArr, wga wgaVar, long[] jArr, t91 t91Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = wgaVar;
        this.d = jArr;
        this.e = t91Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cn.g3(new s91(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                long j = jArr[0];
                t91 t91Var = this.e;
                if (j <= 0) {
                    t91Var.dismiss();
                    break;
                } else {
                    cn.h3(new qu0(t91Var, (byte) 17), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    break;
                }
        }
    }
}
