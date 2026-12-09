// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class t5f extends v4f {
    @Override // v4f
    public final void a(j1f j1fVar, j1f j1fVar2, long j) {
        g3f g3fVar = (g3f) fef.l(j1fVar, j);
        g3f g3fVar2 = (g3f) fef.l(j1fVar2, j);
        int size = g3fVar.size();
        int size2 = g3fVar2.size();
        if (size > 0 && size2 > 0) {
            if (!g3fVar.zza()) {
                g3fVar = g3fVar.zza(size2 + size);
            }
            g3fVar.addAll(g3fVar2);
        }
        if (size > 0) {
            g3fVar2 = g3fVar;
        }
        fef.d(j, j1fVar, g3fVar2);
    }

    @Override // v4f
    public final void b(long j, Object obj) {
        ((g3f) fef.l(obj, j)).zzb();
    }
}
