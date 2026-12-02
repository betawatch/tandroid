// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class f3f extends h2f {
    @Override // h2f
    public final void a(vye vyeVar, vye vyeVar2, long j) {
        s0f s0fVar = (s0f) sbf.l(vyeVar, j);
        s0f s0fVar2 = (s0f) sbf.l(vyeVar2, j);
        int size = s0fVar.size();
        int size2 = s0fVar2.size();
        if (size > 0 && size2 > 0) {
            if (!s0fVar.zza()) {
                s0fVar = s0fVar.zza(size2 + size);
            }
            s0fVar.addAll(s0fVar2);
        }
        if (size > 0) {
            s0fVar2 = s0fVar;
        }
        sbf.d(j, vyeVar, s0fVar2);
    }

    @Override // h2f
    public final void b(long j, Object obj) {
        ((s0f) sbf.l(obj, j)).zzb();
    }
}
