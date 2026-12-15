// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class p7f extends r6f {
    @Override // r6f
    public final void a(f3f f3fVar, f3f f3fVar2, long j) {
        c5f c5fVar = (c5f) bgf.l(f3fVar, j);
        c5f c5fVar2 = (c5f) bgf.l(f3fVar2, j);
        int size = c5fVar.size();
        int size2 = c5fVar2.size();
        if (size > 0 && size2 > 0) {
            if (!c5fVar.zza()) {
                c5fVar = c5fVar.zza(size2 + size);
            }
            c5fVar.addAll(c5fVar2);
        }
        if (size > 0) {
            c5fVar2 = c5fVar;
        }
        bgf.d(j, f3fVar, c5fVar2);
    }

    @Override // r6f
    public final void b(long j, Object obj) {
        ((c5f) bgf.l(obj, j)).zzb();
    }
}
