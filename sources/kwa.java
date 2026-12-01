// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xza b;
    public final /* synthetic */ long c;

    public /* synthetic */ kwa(xza xzaVar, long j, byte b) {
        this.a = b;
        this.b = xzaVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                xzaVar.T1(j);
                break;
            case 1:
                xzaVar.T1(j);
                break;
            case 2:
                iwa iwaVar = xzaVar.o3;
                xzaVar.u2(1, true, null);
                if (j > 0) {
                    gl.r(iwaVar);
                    gl.d3(iwaVar);
                    break;
                }
                break;
            case 3:
                xzaVar.T1(j);
                break;
            case 4:
                xzaVar.T1(j);
                break;
            case 5:
                c4b c4bVar = new c4b(xzaVar.getContext(), xzaVar.H0, this.c, 10, null, new vba(xzaVar, new boolean[]{false}, (byte) 23), 0L);
                c4bVar.setOnDismissListener(new sxa(xzaVar, (byte) 0));
                c4bVar.show();
                break;
            case 6:
                xzaVar.P1(j);
                break;
            case 7:
                xzaVar.T1(j);
                break;
            case 8:
                xzaVar.P1(j);
                break;
            case 9:
                xzaVar.T1(j);
                break;
            case 10:
                xzaVar.P1(j);
                break;
            case 11:
                xzaVar.T1(j);
                break;
            default:
                xzaVar.P1(j);
                break;
        }
    }
}
