// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;
    public final /* synthetic */ long c;

    public /* synthetic */ dxa(q0b q0bVar, long j, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                q0bVar.T1(j);
                break;
            case 1:
                q0bVar.T1(j);
                break;
            case 2:
                bxa bxaVar = q0bVar.o3;
                q0bVar.u2(1, true, null);
                if (j > 0) {
                    pl.r(bxaVar);
                    pl.e3(bxaVar);
                    break;
                }
                break;
            case 3:
                q0bVar.T1(j);
                break;
            case 4:
                q0bVar.T1(j);
                break;
            case 5:
                v4b v4bVar = new v4b(q0bVar.getContext(), q0bVar.H0, this.c, 10, null, new kca(q0bVar, new boolean[]{false}, (byte) 23), 0L);
                v4bVar.setOnDismissListener(new lya(q0bVar, (byte) 0));
                v4bVar.show();
                break;
            case 6:
                q0bVar.P1(j);
                break;
            case 7:
                q0bVar.T1(j);
                break;
            case 8:
                q0bVar.P1(j);
                break;
            case 9:
                q0bVar.T1(j);
                break;
            case 10:
                q0bVar.P1(j);
                break;
            case 11:
                q0bVar.T1(j);
                break;
            default:
                q0bVar.P1(j);
                break;
        }
    }
}
