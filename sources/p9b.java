// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;
    public final /* synthetic */ long c;

    public /* synthetic */ p9b(hdb hdbVar, long j, byte b) {
        this.a = b;
        this.b = hdbVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        hdb hdbVar = this.b;
        switch (b) {
            case 0:
                hdbVar.Y1(j);
                break;
            case 1:
                hdbVar.Y1(j);
                break;
            case 2:
                n9b n9bVar = hdbVar.y3;
                hdbVar.D2(1, true, null);
                if (j > 0) {
                    an.r(n9bVar);
                    an.h3(n9bVar);
                    break;
                }
                break;
            case 3:
                hdbVar.Y1(j);
                break;
            case 4:
                mhb mhbVar = new mhb(hdbVar.getContext(), hdbVar.K0, this.c, 10, null, new uab(hdbVar, new boolean[]{false}, (byte) 5), 0L);
                mhbVar.setOnDismissListener(new wab(hdbVar, (byte) 0));
                mhbVar.show();
                break;
            case 5:
                hdbVar.Y1(j);
                break;
            case 6:
                hdbVar.U1(j);
                break;
            case 7:
                hdbVar.Y1(j);
                break;
            case 8:
                hdbVar.U1(j);
                break;
            case 9:
                hdbVar.Y1(j);
                break;
            case 10:
                hdbVar.U1(j);
                break;
            case 11:
                hdbVar.Y1(j);
                break;
            default:
                hdbVar.U1(j);
                break;
        }
    }
}
