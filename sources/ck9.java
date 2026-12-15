// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ck9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ xmc c;

    public /* synthetic */ ck9(d7b d7bVar, boolean[] zArr, xmc xmcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = xmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xmc xmcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && xmcVar != null) {
                    zArr[0] = true;
                    xmcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && xmcVar != null) {
                    zArr[0] = true;
                    xmcVar.a(Boolean.TRUE);
                }
                bm.g3(new kn6((byte) 19), 220L);
                break;
            default:
                if (!zArr[0] && xmcVar != null) {
                    xmcVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ck9(byte b, xmc xmcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = xmcVar;
    }
}
