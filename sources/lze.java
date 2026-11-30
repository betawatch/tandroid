// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class lze extends nye {
    @Override // nye
    public final void a(bve bveVar, bve bveVar2, long j) {
        ywe yweVar = (ywe) x7f.l(bveVar, j);
        ywe yweVar2 = (ywe) x7f.l(bveVar2, j);
        int size = yweVar.size();
        int size2 = yweVar2.size();
        if (size > 0 && size2 > 0) {
            if (!yweVar.zza()) {
                yweVar = yweVar.zza(size2 + size);
            }
            yweVar.addAll(yweVar2);
        }
        if (size > 0) {
            yweVar2 = yweVar;
        }
        x7f.d(j, bveVar, yweVar2);
    }

    @Override // nye
    public final void b(long j, Object obj) {
        ((ywe) x7f.l(obj, j)).zzb();
    }
}
