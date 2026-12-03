// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
