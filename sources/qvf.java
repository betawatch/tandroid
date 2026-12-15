// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qvf extends svf {
    @Override // svf
    public final void a(long j, Object obj) {
        ftf ftfVar = (ftf) ((xuf) axf.g(obj, j));
        if (ftfVar.a) {
            ftfVar.a = false;
        }
    }

    @Override // svf
    public final void b(long j, Object obj, Object obj2) {
        xuf xufVar = (xuf) axf.g(obj, j);
        xuf xufVar2 = (xuf) axf.g(obj2, j);
        int size = xufVar.size();
        int size2 = xufVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((ftf) xufVar).a) {
                xufVar = xufVar.zzg(size2 + size);
            }
            xufVar.addAll(xufVar2);
        }
        if (size > 0) {
            xufVar2 = xufVar;
        }
        axf.i(obj, j, xufVar2);
    }
}
