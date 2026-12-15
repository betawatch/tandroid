// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cvf extends evf {
    @Override // evf
    public final void a(long j, Object obj) {
        rsf rsfVar = (rsf) ((juf) mwf.g(obj, j));
        if (rsfVar.a) {
            rsfVar.a = false;
        }
    }

    @Override // evf
    public final void b(long j, Object obj, Object obj2) {
        juf jufVar = (juf) mwf.g(obj, j);
        juf jufVar2 = (juf) mwf.g(obj2, j);
        int size = jufVar.size();
        int size2 = jufVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((rsf) jufVar).a) {
                jufVar = jufVar.zzg(size2 + size);
            }
            jufVar.addAll(jufVar2);
        }
        if (size > 0) {
            jufVar2 = jufVar;
        }
        mwf.i(obj, j, jufVar2);
    }
}
