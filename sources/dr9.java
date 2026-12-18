// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ yvc c;

    public /* synthetic */ dr9(afb afbVar, boolean[] zArr, yvc yvcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = yvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yvc yvcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && yvcVar != null) {
                    zArr[0] = true;
                    yvcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && yvcVar != null) {
                    zArr[0] = true;
                    yvcVar.a(Boolean.TRUE);
                }
                cm.g3(new us6((byte) 19), 220L);
                break;
            default:
                if (!zArr[0] && yvcVar != null) {
                    yvcVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dr9(byte b, yvc yvcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = yvcVar;
    }
}
