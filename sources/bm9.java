// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ cqc c;

    public /* synthetic */ bm9(a9b a9bVar, boolean[] zArr, cqc cqcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = cqcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cqc cqcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && cqcVar != null) {
                    zArr[0] = true;
                    cqcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && cqcVar != null) {
                    zArr[0] = true;
                    cqcVar.a(Boolean.TRUE);
                }
                bm.h3(new ft6((byte) 18), 220L);
                break;
            default:
                if (!zArr[0] && cqcVar != null) {
                    cqcVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ bm9(byte b, cqc cqcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = cqcVar;
    }
}
