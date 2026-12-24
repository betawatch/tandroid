package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
final class zzft extends lsb implements aw4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, nz2 nz2Var) {
        super(1, nz2Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // yg0
    public final nz2 create(nz2 nz2Var) {
        return new zzft(this.zzb, this.zzc, nz2Var);
    }

    @Override // aw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((nz2) obj)).invokeSuspend(emc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        icf.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = yef.a(j, zzfsVar, this);
            j03 j03Var = j03.a;
            if (a == j03Var) {
                return j03Var;
            }
        }
        return emc.a;
    }
}
