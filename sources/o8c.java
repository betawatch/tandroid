// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z8c b;

    public /* synthetic */ o8c(z8c z8cVar, byte b) {
        this.a = b;
        this.b = z8cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ra6 ra6Var;
        byte b = this.a;
        z8c z8cVar = this.b;
        switch (b) {
            case 0:
                z8cVar.P = null;
                z8cVar.j();
                break;
            default:
                long j = z8cVar.b;
                if (!z8cVar.d && z8cVar.y > 0.0f && (ra6Var = (ra6) z8cVar.r.getLayoutManager()) != null && ra6Var.M0() >= z8cVar.s.c.size() - 3) {
                    if (!z8cVar.i()) {
                        f7c f7cVar = xi7.s1(z8cVar.a).j4;
                        long j2 = -j;
                        if (!f7cVar.e(j2)) {
                            f7cVar.o(j2);
                            break;
                        }
                    } else {
                        z8cVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
