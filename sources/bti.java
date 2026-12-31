// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bti extends dti {
    @Override // dti
    public final void a(long j, Object obj) {
        qqi qqiVar = (qqi) ((isi) lui.g(obj, j));
        if (qqiVar.a) {
            qqiVar.a = false;
        }
    }

    @Override // dti
    public final void b(long j, Object obj, Object obj2) {
        isi isiVar = (isi) lui.g(obj, j);
        isi isiVar2 = (isi) lui.g(obj2, j);
        int size = isiVar.size();
        int size2 = isiVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((qqi) isiVar).a) {
                isiVar = isiVar.zzg(size2 + size);
            }
            isiVar.addAll(isiVar2);
        }
        if (size > 0) {
            isiVar2 = isiVar;
        }
        lui.i(obj, j, isiVar2);
    }
}
