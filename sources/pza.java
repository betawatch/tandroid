// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d3b b;
    public final /* synthetic */ long c;

    public /* synthetic */ pza(d3b d3bVar, long j, byte b) {
        this.a = b;
        this.b = d3bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        long j = this.c;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                d3bVar.V1(j);
                break;
            case 1:
                d3bVar.V1(j);
                break;
            case 2:
                nza nzaVar = d3bVar.s3;
                d3bVar.x2(1, true, null);
                if (j > 0) {
                    am.r(nzaVar);
                    am.f3(nzaVar);
                    break;
                }
                break;
            case 3:
                d3bVar.V1(j);
                break;
            case 4:
                d3bVar.V1(j);
                break;
            case 5:
                d3bVar.R1(j);
                break;
            case 6:
                i7b i7bVar = new i7b(d3bVar.getContext(), d3bVar.H0, this.c, 10, null, new zpa(d3bVar, new boolean[]{false}, (byte) 14), 0L);
                i7bVar.setOnDismissListener(new l0b(d3bVar, b2));
                i7bVar.show();
                break;
            case 7:
                d3bVar.V1(j);
                break;
            case 8:
                d3bVar.R1(j);
                break;
            case 9:
                d3bVar.V1(j);
                break;
            case 10:
                d3bVar.R1(j);
                break;
            case 11:
                d3bVar.V1(j);
                break;
            default:
                d3bVar.R1(j);
                break;
        }
    }
}
