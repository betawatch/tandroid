// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class te9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ngc c;

    public /* synthetic */ te9(e1b e1bVar, boolean[] zArr, ngc ngcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = ngcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ngc ngcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && ngcVar != null) {
                    zArr[0] = true;
                    ngcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && ngcVar != null) {
                    zArr[0] = true;
                    ngcVar.a(Boolean.TRUE);
                }
                hl.e3(new zi6((byte) 19), 220L);
                break;
            default:
                if (!zArr[0] && ngcVar != null) {
                    ngcVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ te9(byte b, ngc ngcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = ngcVar;
    }
}
