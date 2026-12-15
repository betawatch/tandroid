// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wac b;

    public /* synthetic */ mac(wac wacVar, byte b) {
        this.a = b;
        this.b = wacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qb6 qb6Var;
        byte b = this.a;
        wac wacVar = this.b;
        switch (b) {
            case 0:
                wacVar.P = null;
                wacVar.j();
                break;
            default:
                long j = wacVar.b;
                if (!wacVar.d && wacVar.y > 0.0f && (qb6Var = (qb6) wacVar.r.getLayoutManager()) != null && qb6Var.M0() >= wacVar.s.c.size() - 3) {
                    if (!wacVar.i()) {
                        d9c d9cVar = oj7.s1(wacVar.a).j4;
                        long j2 = -j;
                        if (!d9cVar.e(j2)) {
                            d9cVar.o(j2);
                            break;
                        }
                    } else {
                        wacVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
