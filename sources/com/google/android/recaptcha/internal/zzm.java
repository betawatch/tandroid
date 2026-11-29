package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class zzm extends yib implements kt4 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ zzg zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ zzxn zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzm(zzgr zzgrVar, zzg zzgVar, long j, zzxn zzxnVar, fy2 fy2Var) {
        super(2, fy2Var);
        this.zzc = zzgrVar;
        this.zzd = zzgVar;
        this.zze = j;
        this.zzf = zzxnVar;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        return new zzm(this.zzc, this.zzd, this.zze, this.zzf, fy2Var);
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzm) create((az2) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhf) r11).zza(r0.zza(), r10) != r3) goto L16;
     */
    @Override // qg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object ah9Var;
        zzgr zzgrVar;
        int i = this.zzb;
        bz2 bz2Var = bz2.a;
        try {
        } catch (zzcg e) {
            ah9Var = new ah9(e);
        }
        if (i == 0) {
            w0f.b(obj);
            zzgrVar = this.zzc;
            zzg zzgVar = this.zzd;
            long j = this.zze;
            zzxn zzxnVar = this.zzf;
            this.zza = zzgrVar;
            this.zzb = 1;
            zzhf zzhfVar = new zzhf(zzgVar.zzk(), new zzd(zzgVar, j, zzxnVar, null), null);
            if (zzhfVar != bz2Var) {
                obj = zzhfVar;
            }
            return bz2Var;
        }
        if (i != 1) {
            w0f.b(obj);
            ah9Var = icc.a;
            return new bh9(ah9Var);
        }
        zzgrVar = (zzgr) this.zza;
        w0f.b(obj);
        this.zza = null;
        this.zzb = 2;
    }
}
