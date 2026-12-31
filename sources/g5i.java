// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class g5i extends i4i {
    @Override // i4i
    public final void a(w0i w0iVar, w0i w0iVar2, long j) {
        u2i u2iVar = (u2i) rdi.l(w0iVar, j);
        u2i u2iVar2 = (u2i) rdi.l(w0iVar2, j);
        int size = u2iVar.size();
        int size2 = u2iVar2.size();
        if (size > 0 && size2 > 0) {
            if (!u2iVar.zza()) {
                u2iVar = u2iVar.zza(size2 + size);
            }
            u2iVar.addAll(u2iVar2);
        }
        if (size > 0) {
            u2iVar2 = u2iVar;
        }
        rdi.d(j, w0iVar, u2iVar2);
    }

    @Override // i4i
    public final void b(long j, Object obj) {
        ((u2i) rdi.l(obj, j)).zzb();
    }
}
