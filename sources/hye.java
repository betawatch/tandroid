// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hye implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rye b;

    public /* synthetic */ hye(rye ryeVar, byte b) {
        this.a = b;
        this.b = ryeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xb6 xb6Var;
        byte b = this.a;
        rye ryeVar = this.b;
        switch (b) {
            case 0:
                ryeVar.S = null;
                ryeVar.j();
                break;
            default:
                long j = ryeVar.b;
                if (!ryeVar.d && ryeVar.y > 0.0f && (xb6Var = (xb6) ryeVar.r.getLayoutManager()) != null && xb6Var.M0() >= ryeVar.s.c.size() - 3) {
                    if (!ryeVar.i()) {
                        wwe wweVar = mk7.w1(ryeVar.a).m4;
                        long j2 = -j;
                        if (!wweVar.f(j2)) {
                            wweVar.p(j2);
                            break;
                        }
                    } else {
                        ryeVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
