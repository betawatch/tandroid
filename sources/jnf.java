// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jnf extends lnf {
    @Override // lnf
    public final void a(long j, Object obj) {
        ykf ykfVar = (ykf) ((qmf) tof.g(obj, j));
        if (ykfVar.a) {
            ykfVar.a = false;
        }
    }

    @Override // lnf
    public final void b(long j, Object obj, Object obj2) {
        qmf qmfVar = (qmf) tof.g(obj, j);
        qmf qmfVar2 = (qmf) tof.g(obj2, j);
        int size = qmfVar.size();
        int size2 = qmfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((ykf) qmfVar).a) {
                qmfVar = qmfVar.zzg(size2 + size);
            }
            qmfVar.addAll(qmfVar2);
        }
        if (size > 0) {
            qmfVar2 = qmfVar;
        }
        tof.i(obj, j, qmfVar2);
    }
}
