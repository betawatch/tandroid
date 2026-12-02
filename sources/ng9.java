// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ qic c;

    public /* synthetic */ ng9(c3b c3bVar, boolean[] zArr, qic qicVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = qicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qic qicVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && qicVar != null) {
                    zArr[0] = true;
                    qicVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && qicVar != null) {
                    zArr[0] = true;
                    qicVar.a(Boolean.TRUE);
                }
                ol.e3(new rk6((byte) 19), 220L);
                break;
            default:
                if (!zArr[0] && qicVar != null) {
                    qicVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ng9(byte b, qic qicVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = qicVar;
    }
}
