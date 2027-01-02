// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class rpa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;
    public final /* synthetic */ long c;

    public /* synthetic */ rpa(bta btaVar, long j, byte b) {
        this.a = b;
        this.b = btaVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        bta btaVar = this.b;
        switch (b) {
            case 0:
                btaVar.Z1(j);
                break;
            case 1:
                btaVar.Z1(j);
                break;
            case 2:
                btaVar.Z1(j);
                break;
            case 3:
                btaVar.V1(j);
                break;
            case 4:
                opa opaVar = btaVar.y3;
                btaVar.E2(1, true, null);
                if (j > 0) {
                    pm.r(opaVar);
                    pm.h3(opaVar);
                    break;
                }
                break;
            case 5:
                btaVar.Z1(j);
                break;
            case 6:
                dxa dxaVar = new dxa(btaVar.getContext(), btaVar.K0, this.c, 10, null, new npa(btaVar, new boolean[]{false}, (byte) 11), 0L);
                dxaVar.setOnDismissListener(new cra(btaVar, (byte) 0));
                dxaVar.show();
                break;
            case 7:
                btaVar.Z1(j);
                break;
            case 8:
                btaVar.V1(j);
                break;
            case 9:
                btaVar.Z1(j);
                break;
            case 10:
                btaVar.V1(j);
                break;
            case 11:
                btaVar.Z1(j);
                break;
            default:
                btaVar.V1(j);
                break;
        }
    }
}
