// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ pic c;

    public /* synthetic */ mg9(b3b b3bVar, boolean[] zArr, pic picVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = picVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pic picVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && picVar != null) {
                    zArr[0] = true;
                    picVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && picVar != null) {
                    zArr[0] = true;
                    picVar.a(Boolean.TRUE);
                }
                ol.e3(new qk6((byte) 19), 220L);
                break;
            default:
                if (!zArr[0] && picVar != null) {
                    picVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ mg9(byte b, pic picVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = picVar;
    }
}
