// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ld9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ gfc c;

    public /* synthetic */ ld9(wza wzaVar, boolean[] zArr, gfc gfcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = gfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gfc gfcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && gfcVar != null) {
                    zArr[0] = true;
                    gfcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && gfcVar != null) {
                    zArr[0] = true;
                    gfcVar.a(Boolean.TRUE);
                }
                gl.e3(new uh6((byte) 19), 220L);
                break;
            default:
                if (!zArr[0] && gfcVar != null) {
                    gfcVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ld9(byte b, gfc gfcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = gfcVar;
    }
}
