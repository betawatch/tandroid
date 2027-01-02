// default package

/* loaded from: classes.dex */
public final class d1h extends zzg {
    @Override // zzg
    public final void a(long j, Object obj) {
        ((qng) ((txg) zch.l(j, obj))).a = false;
    }

    @Override // zzg
    public final void b(dwg dwgVar, dwg dwgVar2, long j) {
        txg txgVar = (txg) zch.l(j, dwgVar);
        txg txgVar2 = (txg) zch.l(j, dwgVar2);
        int size = txgVar.size();
        int size2 = txgVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((qng) txgVar).a) {
                txgVar = txgVar.i(size2 + size);
            }
            txgVar.addAll(txgVar2);
        }
        if (size > 0) {
            txgVar2 = txgVar;
        }
        zch.d(j, dwgVar, txgVar2);
    }
}
