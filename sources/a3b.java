// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o6b b;
    public final /* synthetic */ long c;

    public /* synthetic */ a3b(o6b o6bVar, long j, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                o6bVar.Y1(j);
                break;
            case 1:
                o6bVar.Y1(j);
                break;
            case 2:
                y2b y2bVar = o6bVar.v3;
                o6bVar.D2(1, true, null);
                if (j > 0) {
                    bm.r(y2bVar);
                    bm.g3(y2bVar);
                    break;
                }
                break;
            case 3:
                o6bVar.Y1(j);
                break;
            case 4:
                uab uabVar = new uab(o6bVar.getContext(), o6bVar.H0, this.c, 10, null, new qma(o6bVar, new boolean[]{false}, (byte) 25), 0L);
                uabVar.setOnDismissListener(new h4b(o6bVar, (byte) 0));
                uabVar.show();
                break;
            case 5:
                o6bVar.Y1(j);
                break;
            case 6:
                o6bVar.U1(j);
                break;
            case 7:
                o6bVar.Y1(j);
                break;
            case 8:
                o6bVar.U1(j);
                break;
            case 9:
                o6bVar.Y1(j);
                break;
            case 10:
                o6bVar.U1(j);
                break;
            case 11:
                o6bVar.Y1(j);
                break;
            default:
                o6bVar.U1(j);
                break;
        }
    }
}
