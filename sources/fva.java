// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sya b;
    public final /* synthetic */ long c;

    public /* synthetic */ fva(sya syaVar, long j, byte b) {
        this.a = b;
        this.b = syaVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                syaVar.Z1(j);
                break;
            case 1:
                syaVar.Z1(j);
                break;
            case 2:
                dva dvaVar = syaVar.s3;
                syaVar.A2(1, true, null);
                if (j > 0) {
                    hl.r(dvaVar);
                    hl.d3(dvaVar);
                    break;
                }
                break;
            case 3:
                syaVar.Z1(j);
                break;
            case 4:
                syaVar.Z1(j);
                break;
            case 5:
                x2b x2bVar = new x2b(syaVar.getContext(), syaVar.J0, this.c, 10, null, new yaa(syaVar, new boolean[]{false}, (byte) 22), 0L);
                x2bVar.setOnDismissListener(new nwa(syaVar, (byte) 0));
                x2bVar.show();
                break;
            case 6:
                syaVar.V1(j);
                break;
            case 7:
                syaVar.Z1(j);
                break;
            case 8:
                syaVar.V1(j);
                break;
            case 9:
                syaVar.Z1(j);
                break;
            case 10:
                syaVar.V1(j);
                break;
            case 11:
                syaVar.Z1(j);
                break;
            default:
                syaVar.V1(j);
                break;
        }
    }
}
