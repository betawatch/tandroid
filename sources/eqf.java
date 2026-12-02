// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class eqf extends gqf {
    @Override // gqf
    public final void a(long j, Object obj) {
        tnf tnfVar = (tnf) ((lpf) orf.g(obj, j));
        if (tnfVar.a) {
            tnfVar.a = false;
        }
    }

    @Override // gqf
    public final void b(long j, Object obj, Object obj2) {
        lpf lpfVar = (lpf) orf.g(obj, j);
        lpf lpfVar2 = (lpf) orf.g(obj2, j);
        int size = lpfVar.size();
        int size2 = lpfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((tnf) lpfVar).a) {
                lpfVar = lpfVar.zzg(size2 + size);
            }
            lpfVar.addAll(lpfVar2);
        }
        if (size > 0) {
            lpfVar2 = lpfVar;
        }
        orf.i(obj, j, lpfVar2);
    }
}
