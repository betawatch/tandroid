// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d4e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n4e b;

    public /* synthetic */ d4e(n4e n4eVar, byte b) {
        this.a = b;
        this.b = n4eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xh6 xh6Var;
        byte b = this.a;
        n4e n4eVar = this.b;
        switch (b) {
            case 0:
                n4eVar.S = null;
                n4eVar.j();
                break;
            default:
                long j = n4eVar.b;
                if (!n4eVar.d && n4eVar.y > 0.0f && (xh6Var = (xh6) n4eVar.r.getLayoutManager()) != null && xh6Var.M0() >= n4eVar.s.c.size() - 3) {
                    if (!n4eVar.i()) {
                        u2e u2eVar = kq7.w1(n4eVar.a).m4;
                        long j2 = -j;
                        if (!u2eVar.f(j2)) {
                            u2eVar.p(j2);
                            break;
                        }
                    } else {
                        n4eVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
