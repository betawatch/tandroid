// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d3c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o3c b;

    public /* synthetic */ d3c(o3c o3cVar, byte b) {
        this.a = b;
        this.b = o3cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v66 v66Var;
        byte b = this.a;
        o3c o3cVar = this.b;
        switch (b) {
            case 0:
                o3cVar.P = null;
                o3cVar.j();
                break;
            default:
                long j = o3cVar.b;
                if (!o3cVar.d && o3cVar.y > 0.0f && (v66Var = (v66) o3cVar.r.getLayoutManager()) != null && v66Var.M0() >= o3cVar.s.c.size() - 3) {
                    if (!o3cVar.i()) {
                        s1c s1cVar = ye7.t1(o3cVar.a).h4;
                        long j2 = -j;
                        if (!s1cVar.e(j2)) {
                            s1cVar.o(j2);
                            break;
                        }
                    } else {
                        o3cVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
