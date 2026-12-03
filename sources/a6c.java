// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class a6c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l6c b;

    public /* synthetic */ a6c(l6c l6cVar, byte b) {
        this.a = b;
        this.b = l6cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v86 v86Var;
        byte b = this.a;
        l6c l6cVar = this.b;
        switch (b) {
            case 0:
                l6cVar.P = null;
                l6cVar.j();
                break;
            default:
                long j = l6cVar.b;
                if (!l6cVar.d && l6cVar.y > 0.0f && (v86Var = (v86) l6cVar.r.getLayoutManager()) != null && v86Var.M0() >= l6cVar.s.c.size() - 3) {
                    if (!l6cVar.i()) {
                        q4c q4cVar = zg7.s1(l6cVar.a).h4;
                        long j2 = -j;
                        if (!q4cVar.e(j2)) {
                            q4cVar.o(j2);
                            break;
                        }
                    } else {
                        l6cVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
