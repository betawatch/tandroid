// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cjf extends eif {
    @Override // eif
    public final void a(sef sefVar, sef sefVar2, long j) {
        pgf pgfVar = (pgf) nrf.l(sefVar, j);
        pgf pgfVar2 = (pgf) nrf.l(sefVar2, j);
        int size = pgfVar.size();
        int size2 = pgfVar2.size();
        if (size > 0 && size2 > 0) {
            if (!pgfVar.zza()) {
                pgfVar = pgfVar.zza(size2 + size);
            }
            pgfVar.addAll(pgfVar2);
        }
        if (size > 0) {
            pgfVar2 = pgfVar;
        }
        nrf.d(j, sefVar, pgfVar2);
    }

    @Override // eif
    public final void b(long j, Object obj) {
        ((pgf) nrf.l(obj, j)).zzb();
    }
}
