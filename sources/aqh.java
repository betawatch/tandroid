// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class aqh extends cqh {
    @Override // cqh
    public final void a(long j, Object obj) {
        onh onhVar = (onh) ((hph) krh.g(obj, j));
        if (onhVar.a) {
            onhVar.a = false;
        }
    }

    @Override // cqh
    public final void b(long j, Object obj, Object obj2) {
        hph hphVar = (hph) krh.g(obj, j);
        hph hphVar2 = (hph) krh.g(obj2, j);
        int size = hphVar.size();
        int size2 = hphVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((onh) hphVar).a) {
                hphVar = hphVar.zzg(size2 + size);
            }
            hphVar.addAll(hphVar2);
        }
        if (size > 0) {
            hphVar2 = hphVar;
        }
        krh.i(obj, j, hphVar2);
    }
}
