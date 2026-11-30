// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bpf extends dpf {
    @Override // dpf
    public final void a(long j, Object obj) {
        qmf qmfVar = (qmf) ((iof) lqf.g(obj, j));
        if (qmfVar.a) {
            qmfVar.a = false;
        }
    }

    @Override // dpf
    public final void b(long j, Object obj, Object obj2) {
        iof iofVar = (iof) lqf.g(obj, j);
        iof iofVar2 = (iof) lqf.g(obj2, j);
        int size = iofVar.size();
        int size2 = iofVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((qmf) iofVar).a) {
                iofVar = iofVar.zzg(size2 + size);
            }
            iofVar.addAll(iofVar2);
        }
        if (size > 0) {
            iofVar2 = iofVar;
        }
        lqf.i(obj, j, iofVar2);
    }
}
