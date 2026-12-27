// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q2e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a3e b;

    public /* synthetic */ q2e(a3e a3eVar, byte b) {
        this.a = b;
        this.b = a3eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vh6 vh6Var;
        byte b = this.a;
        a3e a3eVar = this.b;
        switch (b) {
            case 0:
                a3eVar.S = null;
                a3eVar.j();
                break;
            default:
                long j = a3eVar.b;
                if (!a3eVar.d && a3eVar.y > 0.0f && (vh6Var = (vh6) a3eVar.r.getLayoutManager()) != null && vh6Var.M0() >= a3eVar.s.c.size() - 3) {
                    if (!a3eVar.i()) {
                        h1e h1eVar = wp7.w1(a3eVar.a).m4;
                        long j2 = -j;
                        if (!h1eVar.f(j2)) {
                            h1eVar.p(j2);
                            break;
                        }
                    } else {
                        a3eVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
