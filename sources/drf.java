// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class drf extends frf {
    @Override // frf
    public final void a(long j, Object obj) {
        sof sofVar = (sof) ((kqf) nsf.g(obj, j));
        if (sofVar.a) {
            sofVar.a = false;
        }
    }

    @Override // frf
    public final void b(long j, Object obj, Object obj2) {
        kqf kqfVar = (kqf) nsf.g(obj, j);
        kqf kqfVar2 = (kqf) nsf.g(obj2, j);
        int size = kqfVar.size();
        int size2 = kqfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((sof) kqfVar).a) {
                kqfVar = kqfVar.zzg(size2 + size);
            }
            kqfVar.addAll(kqfVar2);
        }
        if (size > 0) {
            kqfVar2 = kqfVar;
        }
        nsf.i(obj, j, kqfVar2);
    }
}
