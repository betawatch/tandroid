// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t2c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e3c b;

    public /* synthetic */ t2c(e3c e3cVar, byte b) {
        this.a = b;
        this.b = e3cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a66 a66Var;
        byte b = this.a;
        e3c e3cVar = this.b;
        switch (b) {
            case 0:
                e3cVar.P = null;
                e3cVar.j();
                break;
            default:
                long j = e3cVar.b;
                if (!e3cVar.d && e3cVar.y > 0.0f && (a66Var = (a66) e3cVar.r.getLayoutManager()) != null && a66Var.M0() >= e3cVar.s.c.size() - 3) {
                    if (!e3cVar.i()) {
                        h1c h1cVar = ce7.s1(e3cVar.a).h4;
                        long j2 = -j;
                        if (!h1cVar.e(j2)) {
                            h1cVar.o(j2);
                            break;
                        }
                    } else {
                        e3cVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
