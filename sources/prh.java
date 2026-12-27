// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class prh extends rrh {
    @Override // rrh
    public final void a(long j, Object obj) {
        dph dphVar = (dph) ((wqh) zsh.g(obj, j));
        if (dphVar.a) {
            dphVar.a = false;
        }
    }

    @Override // rrh
    public final void b(long j, Object obj, Object obj2) {
        wqh wqhVar = (wqh) zsh.g(obj, j);
        wqh wqhVar2 = (wqh) zsh.g(obj2, j);
        int size = wqhVar.size();
        int size2 = wqhVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((dph) wqhVar).a) {
                wqhVar = wqhVar.zzg(size2 + size);
            }
            wqhVar.addAll(wqhVar2);
        }
        if (size > 0) {
            wqhVar2 = wqhVar;
        }
        zsh.i(obj, j, wqhVar2);
    }
}
