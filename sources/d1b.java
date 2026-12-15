// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t4b b;
    public final /* synthetic */ long c;

    public /* synthetic */ d1b(t4b t4bVar, long j, byte b) {
        this.a = b;
        this.b = t4bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                t4bVar.V1(j);
                break;
            case 1:
                t4bVar.V1(j);
                break;
            case 2:
                b1b b1bVar = t4bVar.s3;
                t4bVar.w2(1, true, null);
                if (j > 0) {
                    bm.r(b1bVar);
                    bm.f3(b1bVar);
                    break;
                }
                break;
            case 3:
                t4bVar.V1(j);
                break;
            case 4:
                t4bVar.V1(j);
                break;
            case 5:
                t4bVar.R1(j);
                break;
            case 6:
                z8b z8bVar = new z8b(t4bVar.getContext(), t4bVar.H0, this.c, 10, null, new bra(t4bVar, new boolean[]{false}, (byte) 16), 0L);
                z8bVar.setOnDismissListener(new j2b(t4bVar, (byte) 0));
                z8bVar.show();
                break;
            case 7:
                t4bVar.V1(j);
                break;
            case 8:
                t4bVar.R1(j);
                break;
            case 9:
                t4bVar.V1(j);
                break;
            case 10:
                t4bVar.R1(j);
                break;
            case 11:
                t4bVar.V1(j);
                break;
            default:
                t4bVar.R1(j);
                break;
        }
    }
}
