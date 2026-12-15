// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class n7f extends p6f {
    @Override // p6f
    public final void a(d3f d3fVar, d3f d3fVar2, long j) {
        a5f a5fVar = (a5f) zff.l(d3fVar, j);
        a5f a5fVar2 = (a5f) zff.l(d3fVar2, j);
        int size = a5fVar.size();
        int size2 = a5fVar2.size();
        if (size > 0 && size2 > 0) {
            if (!a5fVar.zza()) {
                a5fVar = a5fVar.zza(size2 + size);
            }
            a5fVar.addAll(a5fVar2);
        }
        if (size > 0) {
            a5fVar2 = a5fVar;
        }
        zff.d(j, d3fVar, a5fVar2);
    }

    @Override // p6f
    public final void b(long j, Object obj) {
        ((a5f) zff.l(obj, j)).zzb();
    }
}
