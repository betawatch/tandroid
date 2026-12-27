// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ege c;

    public /* synthetic */ qr9(tfb tfbVar, boolean[] zArr, ege egeVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = egeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ege egeVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && egeVar != null) {
                    zArr[0] = true;
                    egeVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && egeVar != null) {
                    zArr[0] = true;
                    egeVar.a(Boolean.TRUE);
                }
                an.i3(new i07((byte) 17), 220L);
                break;
            default:
                if (!zArr[0] && egeVar != null) {
                    egeVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qr9(byte b, ege egeVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = egeVar;
    }
}
