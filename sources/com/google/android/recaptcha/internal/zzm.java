package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzm extends gyb implements l05 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ zzg zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ zzxn zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzm(zzgr zzgrVar, zzg zzgVar, long j, zzxn zzxnVar, v03 v03Var) {
        super(2, v03Var);
        this.zzc = zzgrVar;
        this.zzd = zzgVar;
        this.zze = j;
        this.zzf = zzxnVar;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        return new zzm(this.zzc, this.zzd, this.zze, this.zzf, v03Var);
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzm) create((q13) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhf) r11).zza(r0.zza(), r10) != r3) goto L16;
     */
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object cu9Var;
        zzgr zzgrVar;
        int i = this.zzb;
        r13 r13Var = r13.a;
        try {
        } catch (zzcg e) {
            cu9Var = new cu9(e);
        }
        if (i == 0) {
            wjf.b(obj);
            zzgrVar = this.zzc;
            zzg zzgVar = this.zzd;
            long j = this.zze;
            zzxn zzxnVar = this.zzf;
            this.zza = zzgrVar;
            this.zzb = 1;
            zzhf zzhfVar = new zzhf(zzgVar.zzk(), new zzd(zzgVar, j, zzxnVar, null), null);
            if (zzhfVar != r13Var) {
                obj = zzhfVar;
            }
            return r13Var;
        }
        if (i != 1) {
            wjf.b(obj);
            cu9Var = fsc.a;
            return new du9(cu9Var);
        }
        zzgrVar = (zzgr) this.zza;
        wjf.b(obj);
        this.zza = null;
        this.zzb = 2;
    }
}
