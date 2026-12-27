// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class c2h extends e1h {
    @Override // e1h
    public final void a(sxg sxgVar, sxg sxgVar2, long j) {
        pzg pzgVar = (pzg) nah.l(sxgVar, j);
        pzg pzgVar2 = (pzg) nah.l(sxgVar2, j);
        int size = pzgVar.size();
        int size2 = pzgVar2.size();
        if (size > 0 && size2 > 0) {
            if (!pzgVar.zza()) {
                pzgVar = pzgVar.zza(size2 + size);
            }
            pzgVar.addAll(pzgVar2);
        }
        if (size > 0) {
            pzgVar2 = pzgVar;
        }
        nah.d(j, sxgVar, pzgVar2);
    }

    @Override // e1h
    public final void b(long j, Object obj) {
        ((pzg) nah.l(obj, j)).zzb();
    }
}
