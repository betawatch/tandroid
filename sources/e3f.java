// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class e3f extends g2f {
    @Override // g2f
    public final void a(uye uyeVar, uye uyeVar2, long j) {
        r0f r0fVar = (r0f) rbf.l(uyeVar, j);
        r0f r0fVar2 = (r0f) rbf.l(uyeVar2, j);
        int size = r0fVar.size();
        int size2 = r0fVar2.size();
        if (size > 0 && size2 > 0) {
            if (!r0fVar.zza()) {
                r0fVar = r0fVar.zza(size2 + size);
            }
            r0fVar.addAll(r0fVar2);
        }
        if (size > 0) {
            r0fVar2 = r0fVar;
        }
        rbf.d(j, uyeVar, r0fVar2);
    }

    @Override // g2f
    public final void b(long j, Object obj) {
        ((r0f) rbf.l(obj, j)).zzb();
    }
}
