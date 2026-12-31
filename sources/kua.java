// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class kua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxa b;
    public final /* synthetic */ long c;

    public /* synthetic */ kua(zxa zxaVar, long j, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                zxaVar.Z1(j);
                break;
            case 1:
                zxaVar.Z1(j);
                break;
            case 2:
                zxaVar.Z1(j);
                break;
            case 3:
                zxaVar.V1(j);
                break;
            case 4:
                rua ruaVar = zxaVar.y3;
                zxaVar.E2(1, true, null);
                if (j > 0) {
                    pm.r(ruaVar);
                    pm.h3(ruaVar);
                    break;
                }
                break;
            case 5:
                zxaVar.Z1(j);
                break;
            case 6:
                c2b c2bVar = new c2b(zxaVar.getContext(), zxaVar.K0, this.c, 10, null, new jua(zxaVar, new boolean[]{false}, (byte) 11), 0L);
                c2bVar.setOnDismissListener(new yva(zxaVar, (byte) 0));
                c2bVar.show();
                break;
            case 7:
                zxaVar.Z1(j);
                break;
            case 8:
                zxaVar.V1(j);
                break;
            case 9:
                zxaVar.Z1(j);
                break;
            case 10:
                zxaVar.V1(j);
                break;
            case 11:
                zxaVar.Z1(j);
                break;
            default:
                zxaVar.V1(j);
                break;
        }
    }
}
