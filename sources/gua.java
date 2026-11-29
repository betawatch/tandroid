// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sxa b;
    public final /* synthetic */ long c;

    public /* synthetic */ gua(sxa sxaVar, long j, byte b) {
        this.a = b;
        this.b = sxaVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                sxaVar.Z1(j);
                break;
            case 1:
                sxaVar.Z1(j);
                break;
            case 2:
                eua euaVar = sxaVar.s3;
                sxaVar.A2(1, true, null);
                if (j > 0) {
                    hm.r(euaVar);
                    hm.c3(euaVar);
                    break;
                }
                break;
            case 3:
                sxaVar.Z1(j);
                break;
            case 4:
                sxaVar.Z1(j);
                break;
            case 5:
                x1b x1bVar = new x1b(sxaVar.getContext(), sxaVar.J0, this.c, 10, null, new naa(sxaVar, new boolean[]{false}, (byte) 19), 0L);
                x1bVar.setOnDismissListener(new mva(sxaVar, (byte) 0));
                x1bVar.show();
                break;
            case 6:
                sxaVar.V1(j);
                break;
            case 7:
                sxaVar.Z1(j);
                break;
            case 8:
                sxaVar.V1(j);
                break;
            case 9:
                sxaVar.Z1(j);
                break;
            case 10:
                sxaVar.V1(j);
                break;
            case 11:
                sxaVar.Z1(j);
                break;
            default:
                sxaVar.V1(j);
                break;
        }
    }
}
