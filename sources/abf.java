// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class abf extends caf {
    @Override // caf
    public final void a(q6f q6fVar, q6f q6fVar2, long j) {
        n8f n8fVar = (n8f) mjf.l(q6fVar, j);
        n8f n8fVar2 = (n8f) mjf.l(q6fVar2, j);
        int size = n8fVar.size();
        int size2 = n8fVar2.size();
        if (size > 0 && size2 > 0) {
            if (!n8fVar.zza()) {
                n8fVar = n8fVar.zza(size2 + size);
            }
            n8fVar.addAll(n8fVar2);
        }
        if (size > 0) {
            n8fVar2 = n8fVar;
        }
        mjf.d(j, q6fVar, n8fVar2);
    }

    @Override // caf
    public final void b(long j, Object obj) {
        ((n8f) mjf.l(obj, j)).zzb();
    }
}
