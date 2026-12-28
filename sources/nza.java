// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class nza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;
    public final /* synthetic */ long c;

    public /* synthetic */ nza(c3b c3bVar, long j, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                c3bVar.Y1(j);
                break;
            case 1:
                c3bVar.Y1(j);
                break;
            case 2:
                lza lzaVar = c3bVar.y3;
                c3bVar.D2(1, true, null);
                if (j > 0) {
                    nm.r(lzaVar);
                    nm.h3(lzaVar);
                    break;
                }
                break;
            case 3:
                c3bVar.Y1(j);
                break;
            case 4:
                h7b h7bVar = new h7b(c3bVar.getContext(), c3bVar.K0, this.c, 10, null, new r0b((Object) c3bVar, (Object) new boolean[]{false}, (byte) 4), 0L);
                h7bVar.setOnDismissListener(new t0b(c3bVar, (byte) 0));
                h7bVar.show();
                break;
            case 5:
                c3bVar.Y1(j);
                break;
            case 6:
                c3bVar.U1(j);
                break;
            case 7:
                c3bVar.Y1(j);
                break;
            case 8:
                c3bVar.U1(j);
                break;
            case 9:
                c3bVar.Y1(j);
                break;
            case 10:
                c3bVar.U1(j);
                break;
            case 11:
                c3bVar.Y1(j);
                break;
            default:
                c3bVar.U1(j);
                break;
        }
    }
}
