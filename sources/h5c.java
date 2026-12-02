// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h5c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s5c b;

    public /* synthetic */ h5c(s5c s5cVar, byte b) {
        this.a = b;
        this.b = s5cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a86 a86Var;
        byte b = this.a;
        s5c s5cVar = this.b;
        switch (b) {
            case 0:
                s5cVar.P = null;
                s5cVar.j();
                break;
            default:
                long j = s5cVar.b;
                if (!s5cVar.d && s5cVar.y > 0.0f && (a86Var = (a86) s5cVar.r.getLayoutManager()) != null && a86Var.M0() >= s5cVar.s.c.size() - 3) {
                    if (!s5cVar.i()) {
                        x3c x3cVar = fg7.s1(s5cVar.a).h4;
                        long j2 = -j;
                        if (!x3cVar.e(j2)) {
                            x3cVar.o(j2);
                            break;
                        }
                    } else {
                        s5cVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
