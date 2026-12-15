// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ cnc c;

    public /* synthetic */ fk9(g7b g7bVar, boolean[] zArr, cnc cncVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = cncVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cnc cncVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && cncVar != null) {
                    zArr[0] = true;
                    cncVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && cncVar != null) {
                    zArr[0] = true;
                    cncVar.a(Boolean.TRUE);
                }
                bm.g3(new nn6((byte) 19), 220L);
                break;
            default:
                if (!zArr[0] && cncVar != null) {
                    cncVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fk9(byte b, cnc cncVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = cncVar;
    }
}
