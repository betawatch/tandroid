package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzm extends uyb implements j15 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ zzg zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ zzxn zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzm(zzgr zzgrVar, zzg zzgVar, long j, zzxn zzxnVar, o13 o13Var) {
        super(2, o13Var);
        this.zzc = zzgrVar;
        this.zzd = zzgVar;
        this.zze = j;
        this.zzf = zzxnVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        return new zzm(this.zzc, this.zzd, this.zze, this.zzf, o13Var);
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzm) create((j23) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhf) r11).zza(r0.zza(), r10) != r3) goto L16;
     */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object pu9Var;
        zzgr zzgrVar;
        int i = this.zzb;
        k23 k23Var = k23.a;
        try {
        } catch (zzcg e) {
            pu9Var = new pu9(e);
        }
        if (i == 0) {
            c4h.b(obj);
            zzgrVar = this.zzc;
            zzg zzgVar = this.zzd;
            long j = this.zze;
            zzxn zzxnVar = this.zzf;
            this.zza = zzgrVar;
            this.zzb = 1;
            zzhf zzhfVar = new zzhf(zzgVar.zzk(), new zzd(zzgVar, j, zzxnVar, null), null);
            if (zzhfVar != k23Var) {
                obj = zzhfVar;
            }
            return k23Var;
        }
        if (i != 1) {
            c4h.b(obj);
            pu9Var = fce.a;
            return new qu9(pu9Var);
        }
        zzgrVar = (zzgr) this.zza;
        c4h.b(obj);
        this.zza = null;
        this.zzb = 2;
    }
}
