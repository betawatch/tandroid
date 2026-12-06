// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class aza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m2b b;
    public final /* synthetic */ long c;

    public /* synthetic */ aza(m2b m2bVar, long j, byte b) {
        this.a = b;
        this.b = m2bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                m2bVar.T1(j);
                break;
            case 1:
                m2bVar.T1(j);
                break;
            case 2:
                yya yyaVar = m2bVar.o3;
                m2bVar.u2(1, true, null);
                if (j > 0) {
                    ul.r(yyaVar);
                    ul.e3(yyaVar);
                    break;
                }
                break;
            case 3:
                m2bVar.T1(j);
                break;
            case 4:
                m2bVar.T1(j);
                break;
            case 5:
                q6b q6bVar = new q6b(m2bVar.getContext(), m2bVar.H0, this.c, 10, null, new yza((Object) m2bVar, (Object) new boolean[]{false}, (byte) 4), 0L);
                q6bVar.setOnDismissListener(new h0b(m2bVar, (byte) 0));
                q6bVar.show();
                break;
            case 6:
                m2bVar.P1(j);
                break;
            case 7:
                m2bVar.T1(j);
                break;
            case 8:
                m2bVar.P1(j);
                break;
            case 9:
                m2bVar.T1(j);
                break;
            case 10:
                m2bVar.P1(j);
                break;
            case 11:
                m2bVar.T1(j);
                break;
            default:
                m2bVar.P1(j);
                break;
        }
    }
}
