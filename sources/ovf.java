// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ovf extends qvf {
    @Override // qvf
    public final void a(long j, Object obj) {
        dtf dtfVar = (dtf) ((vuf) ywf.g(obj, j));
        if (dtfVar.a) {
            dtfVar.a = false;
        }
    }

    @Override // qvf
    public final void b(long j, Object obj, Object obj2) {
        vuf vufVar = (vuf) ywf.g(obj, j);
        vuf vufVar2 = (vuf) ywf.g(obj2, j);
        int size = vufVar.size();
        int size2 = vufVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((dtf) vufVar).a) {
                vufVar = vufVar.zzg(size2 + size);
            }
            vufVar.addAll(vufVar2);
        }
        if (size > 0) {
            vufVar2 = vufVar;
        }
        ywf.i(obj, j, vufVar2);
    }
}
