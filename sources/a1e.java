// default package

/* loaded from: classes.dex */
public final class a1e extends wzd {
    @Override // wzd
    public final void a(long j, Object obj) {
        ((jnd) ((qxd) xce.l(j, obj))).a = false;
    }

    @Override // wzd
    public final void b(zvd zvdVar, zvd zvdVar2, long j) {
        qxd qxdVar = (qxd) xce.l(j, zvdVar);
        qxd qxdVar2 = (qxd) xce.l(j, zvdVar2);
        int size = qxdVar.size();
        int size2 = qxdVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((jnd) qxdVar).a) {
                qxdVar = qxdVar.f(size2 + size);
            }
            qxdVar.addAll(qxdVar2);
        }
        if (size > 0) {
            qxdVar2 = qxdVar;
        }
        xce.d(j, zvdVar, qxdVar2);
    }
}
