// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class r7f extends t6f {
    @Override // t6f
    public final void a(h3f h3fVar, h3f h3fVar2, long j) {
        e5f e5fVar = (e5f) dgf.l(h3fVar, j);
        e5f e5fVar2 = (e5f) dgf.l(h3fVar2, j);
        int size = e5fVar.size();
        int size2 = e5fVar2.size();
        if (size > 0 && size2 > 0) {
            if (!e5fVar.zza()) {
                e5fVar = e5fVar.zza(size2 + size);
            }
            e5fVar.addAll(e5fVar2);
        }
        if (size > 0) {
            e5fVar2 = e5fVar;
        }
        dgf.d(j, h3fVar, e5fVar2);
    }

    @Override // t6f
    public final void b(long j, Object obj) {
        ((e5f) dgf.l(obj, j)).zzb();
    }
}
