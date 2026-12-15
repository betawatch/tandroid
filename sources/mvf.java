// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class mvf extends ovf {
    @Override // ovf
    public final void a(long j, Object obj) {
        btf btfVar = (btf) ((tuf) wwf.g(obj, j));
        if (btfVar.a) {
            btfVar.a = false;
        }
    }

    @Override // ovf
    public final void b(long j, Object obj, Object obj2) {
        tuf tufVar = (tuf) wwf.g(obj, j);
        tuf tufVar2 = (tuf) wwf.g(obj2, j);
        int size = tufVar.size();
        int size2 = tufVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((btf) tufVar).a) {
                tufVar = tufVar.zzg(size2 + size);
            }
            tufVar.addAll(tufVar2);
        }
        if (size > 0) {
            tufVar2 = tufVar;
        }
        wwf.i(obj, j, tufVar2);
    }
}
