// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f5c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q5c b;

    public /* synthetic */ f5c(q5c q5cVar, byte b) {
        this.a = b;
        this.b = q5cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b86 b86Var;
        byte b = this.a;
        q5c q5cVar = this.b;
        switch (b) {
            case 0:
                q5cVar.P = null;
                q5cVar.j();
                break;
            default:
                long j = q5cVar.b;
                if (!q5cVar.d && q5cVar.y > 0.0f && (b86Var = (b86) q5cVar.r.getLayoutManager()) != null && b86Var.M0() >= q5cVar.s.c.size() - 3) {
                    if (!q5cVar.i()) {
                        v3c v3cVar = fg7.s1(q5cVar.a).h4;
                        long j2 = -j;
                        if (!v3cVar.e(j2)) {
                            v3cVar.o(j2);
                            break;
                        }
                    } else {
                        q5cVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
