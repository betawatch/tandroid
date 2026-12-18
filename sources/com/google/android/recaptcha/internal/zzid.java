package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzid extends gyb implements l05 {
    final /* synthetic */ zzif zza;
    final /* synthetic */ zzcy zzb;
    final /* synthetic */ zzye zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzid(zzif zzifVar, zzcy zzcyVar, zzye zzyeVar, v03 v03Var) {
        super(2, v03Var);
        this.zza = zzifVar;
        this.zzb = zzcyVar;
        this.zzc = zzyeVar;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        return new zzid(this.zza, this.zzb, this.zzc, v03Var);
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzid) create((q13) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        wjf.b(obj);
        zzhl zzhlVar = null;
        try {
            try {
                zzhlVar = zzif.zza(this.zza).zza(this.zzb.zzd());
                zzhlVar.zzc();
                zzhlVar.zze(this.zzc.zzd());
                zzyg zzygVar = (zzyg) zzhlVar.zza(zzyg.zzi());
                zzhlVar.zzd();
                return zzygVar;
            } catch (zzcg e) {
                throw e;
            } catch (Exception e2) {
                throw new zzcg(zzce.zzc, zzcd.zzF, e2.getMessage(), null, 8, null);
            }
        } finally {
        }
    }
}
