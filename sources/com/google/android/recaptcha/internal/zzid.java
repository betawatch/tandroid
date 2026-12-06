package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class zzid extends pnb implements ov4 {
    final /* synthetic */ zzif zza;
    final /* synthetic */ zzcy zzb;
    final /* synthetic */ zzye zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzid(zzif zzifVar, zzcy zzcyVar, zzye zzyeVar, bz2 bz2Var) {
        super(2, bz2Var);
        this.zza = zzifVar;
        this.zzb = zzcyVar;
        this.zzc = zzyeVar;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        return new zzid(this.zza, this.zzb, this.zzc, bz2Var);
    }

    @Override // ov4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzid) create((wz2) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        i6f.b(obj);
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
