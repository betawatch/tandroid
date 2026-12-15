// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lac b;

    public /* synthetic */ bac(lac lacVar, byte b) {
        this.a = b;
        this.b = lacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lb6 lb6Var;
        byte b = this.a;
        lac lacVar = this.b;
        switch (b) {
            case 0:
                lacVar.P = null;
                lacVar.j();
                break;
            default:
                long j = lacVar.b;
                if (!lacVar.d && lacVar.y > 0.0f && (lb6Var = (lb6) lacVar.r.getLayoutManager()) != null && lb6Var.M0() >= lacVar.s.c.size() - 3) {
                    if (!lacVar.i()) {
                        s8c s8cVar = ij7.s1(lacVar.a).j4;
                        long j2 = -j;
                        if (!s8cVar.e(j2)) {
                            s8cVar.o(j2);
                            break;
                        }
                    } else {
                        lacVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
