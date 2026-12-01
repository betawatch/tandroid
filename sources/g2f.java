// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class g2f extends i1f {
    @Override // i1f
    public final void a(wxe wxeVar, wxe wxeVar2, long j) {
        tze tzeVar = (tze) raf.l(wxeVar, j);
        tze tzeVar2 = (tze) raf.l(wxeVar2, j);
        int size = tzeVar.size();
        int size2 = tzeVar2.size();
        if (size > 0 && size2 > 0) {
            if (!tzeVar.zza()) {
                tzeVar = tzeVar.zza(size2 + size);
            }
            tzeVar.addAll(tzeVar2);
        }
        if (size > 0) {
            tzeVar2 = tzeVar;
        }
        raf.d(j, wxeVar, tzeVar2);
    }

    @Override // i1f
    public final void b(long j, Object obj) {
        ((tze) raf.l(obj, j)).zzb();
    }
}
