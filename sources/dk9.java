// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ zmc c;

    public /* synthetic */ dk9(e7b e7bVar, boolean[] zArr, zmc zmcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = zmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zmc zmcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && zmcVar != null) {
                    zArr[0] = true;
                    zmcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && zmcVar != null) {
                    zArr[0] = true;
                    zmcVar.a(Boolean.TRUE);
                }
                bm.g3(new ln6((byte) 19), 220L);
                break;
            default:
                if (!zArr[0] && zmcVar != null) {
                    zmcVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dk9(byte b, zmc zmcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = zmcVar;
    }
}
