// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0b b;
    public final /* synthetic */ long c;

    public /* synthetic */ cxa(p0b p0bVar, long j, byte b) {
        this.a = b;
        this.b = p0bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                p0bVar.T1(j);
                break;
            case 1:
                p0bVar.T1(j);
                break;
            case 2:
                axa axaVar = p0bVar.o3;
                p0bVar.u2(1, true, null);
                if (j > 0) {
                    ol.r(axaVar);
                    ol.d3(axaVar);
                    break;
                }
                break;
            case 3:
                p0bVar.T1(j);
                break;
            case 4:
                p0bVar.T1(j);
                break;
            case 5:
                u4b u4bVar = new u4b(p0bVar.getContext(), p0bVar.H0, this.c, 10, null, new jca(p0bVar, new boolean[]{false}, (byte) 23), 0L);
                u4bVar.setOnDismissListener(new kya(p0bVar, (byte) 0));
                u4bVar.show();
                break;
            case 6:
                p0bVar.P1(j);
                break;
            case 7:
                p0bVar.T1(j);
                break;
            case 8:
                p0bVar.P1(j);
                break;
            case 9:
                p0bVar.T1(j);
                break;
            case 10:
                p0bVar.P1(j);
                break;
            case 11:
                p0bVar.T1(j);
                break;
            default:
                p0bVar.P1(j);
                break;
        }
    }
}
