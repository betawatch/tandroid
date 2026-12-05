// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o7c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z7c b;

    public /* synthetic */ o7c(z7c z7cVar, byte b) {
        this.a = b;
        this.b = z7cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g96 g96Var;
        byte b = this.a;
        z7c z7cVar = this.b;
        switch (b) {
            case 0:
                z7cVar.P = null;
                z7cVar.j();
                break;
            default:
                long j = z7cVar.b;
                if (!z7cVar.d && z7cVar.y > 0.0f && (g96Var = (g96) z7cVar.r.getLayoutManager()) != null && g96Var.M0() >= z7cVar.s.c.size() - 3) {
                    if (!z7cVar.i()) {
                        e6c e6cVar = kh7.s1(z7cVar.a).j4;
                        long j2 = -j;
                        if (!e6cVar.e(j2)) {
                            e6cVar.o(j2);
                            break;
                        }
                    } else {
                        z7cVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
