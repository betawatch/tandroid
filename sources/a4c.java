// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a4c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l4c b;

    public /* synthetic */ a4c(l4c l4cVar, byte b) {
        this.a = b;
        this.b = l4cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e76 e76Var;
        byte b = this.a;
        l4c l4cVar = this.b;
        switch (b) {
            case 0:
                l4cVar.P = null;
                l4cVar.j();
                break;
            default:
                long j = l4cVar.b;
                if (!l4cVar.d && l4cVar.y > 0.0f && (e76Var = (e76) l4cVar.r.getLayoutManager()) != null && e76Var.M0() >= l4cVar.s.c.size() - 3) {
                    if (!l4cVar.i()) {
                        p2c p2cVar = ef7.s1(l4cVar.a).h4;
                        long j2 = -j;
                        if (!p2cVar.e(j2)) {
                            p2cVar.o(j2);
                            break;
                        }
                    } else {
                        l4cVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
