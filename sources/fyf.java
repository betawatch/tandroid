// default package

/* loaded from: classes.dex */
public final class fyf extends cxf {
    @Override // cxf
    public final void a(long j, Object obj) {
        ((pkf) ((wuf) bag.l(j, obj))).a = false;
    }

    @Override // cxf
    public final void b(ftf ftfVar, ftf ftfVar2, long j) {
        wuf wufVar = (wuf) bag.l(j, ftfVar);
        wuf wufVar2 = (wuf) bag.l(j, ftfVar2);
        int size = wufVar.size();
        int size2 = wufVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((pkf) wufVar).a) {
                wufVar = wufVar.i(size2 + size);
            }
            wufVar.addAll(wufVar2);
        }
        if (size > 0) {
            wufVar2 = wufVar;
        }
        bag.d(j, ftfVar, wufVar2);
    }
}
