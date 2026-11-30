// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class e1f extends g0f {
    @Override // g0f
    public final void a(uwe uweVar, uwe uweVar2, long j) {
        rye ryeVar = (rye) p9f.l(uweVar, j);
        rye ryeVar2 = (rye) p9f.l(uweVar2, j);
        int size = ryeVar.size();
        int size2 = ryeVar2.size();
        if (size > 0 && size2 > 0) {
            if (!ryeVar.zza()) {
                ryeVar = ryeVar.zza(size2 + size);
            }
            ryeVar.addAll(ryeVar2);
        }
        if (size > 0) {
            ryeVar2 = ryeVar;
        }
        p9f.d(j, uweVar, ryeVar2);
    }

    @Override // g0f
    public final void b(long j, Object obj) {
        ((rye) p9f.l(obj, j)).zzb();
    }
}
