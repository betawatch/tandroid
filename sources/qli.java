// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qli extends sli {
    @Override // sli
    public final void a(long j, Object obj) {
        fji fjiVar = (fji) ((xki) ani.g(obj, j));
        if (fjiVar.a) {
            fjiVar.a = false;
        }
    }

    @Override // sli
    public final void b(long j, Object obj, Object obj2) {
        xki xkiVar = (xki) ani.g(obj, j);
        xki xkiVar2 = (xki) ani.g(obj2, j);
        int size = xkiVar.size();
        int size2 = xkiVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((fji) xkiVar).a) {
                xkiVar = xkiVar.zzg(size2 + size);
            }
            xkiVar.addAll(xkiVar2);
        }
        if (size > 0) {
            xkiVar2 = xkiVar;
        }
        ani.i(obj, j, xkiVar2);
    }
}
