package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzm extends i0c implements q15 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ zzg zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ zzxn zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzm(zzgr zzgrVar, zzg zzgVar, long j, zzxn zzxnVar, x13 x13Var) {
        super(2, x13Var);
        this.zzc = zzgrVar;
        this.zzd = zzgVar;
        this.zze = j;
        this.zzf = zzxnVar;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        return new zzm(this.zzc, this.zzd, this.zze, this.zzf, x13Var);
    }

    @Override // q15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzm) create((s23) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhf) r11).zza(r0.zza(), r10) != r3) goto L16;
     */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object tv9Var;
        zzgr zzgrVar;
        int i = this.zzb;
        t23 t23Var = t23.a;
        try {
        } catch (zzcg e) {
            tv9Var = new tv9(e);
        }
        if (i == 0) {
            jmf.b(obj);
            zzgrVar = this.zzc;
            zzg zzgVar = this.zzd;
            long j = this.zze;
            zzxn zzxnVar = this.zzf;
            this.zza = zzgrVar;
            this.zzb = 1;
            zzhf zzhfVar = new zzhf(zzgVar.zzk(), new zzd(zzgVar, j, zzxnVar, null), null);
            if (zzhfVar != t23Var) {
                obj = zzhfVar;
            }
            return t23Var;
        }
        if (i != 1) {
            jmf.b(obj);
            tv9Var = nuc.a;
            return new uv9(tv9Var);
        }
        zzgrVar = (zzgr) this.zza;
        jmf.b(obj);
        this.zza = null;
        this.zzb = 2;
    }
}
