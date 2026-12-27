package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzm extends b0c implements k15 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ zzg zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ zzxn zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzm(zzgr zzgrVar, zzg zzgVar, long j, zzxn zzxnVar, p13 p13Var) {
        super(2, p13Var);
        this.zzc = zzgrVar;
        this.zzd = zzgVar;
        this.zze = j;
        this.zzf = zzxnVar;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        return new zzm(this.zzc, this.zzd, this.zze, this.zzf, p13Var);
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzm) create((k23) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhf) r11).zza(r0.zza(), r10) != r3) goto L16;
     */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object ov9Var;
        zzgr zzgrVar;
        int i = this.zzb;
        l23 l23Var = l23.a;
        try {
        } catch (zzcg e) {
            ov9Var = new ov9(e);
        }
        if (i == 0) {
            q5h.b(obj);
            zzgrVar = this.zzc;
            zzg zzgVar = this.zzd;
            long j = this.zze;
            zzxn zzxnVar = this.zzf;
            this.zza = zzgrVar;
            this.zzb = 1;
            zzhf zzhfVar = new zzhf(zzgVar.zzk(), new zzd(zzgVar, j, zzxnVar, null), null);
            if (zzhfVar != l23Var) {
                obj = zzhfVar;
            }
            return l23Var;
        }
        if (i != 1) {
            q5h.b(obj);
            ov9Var = rde.a;
            return new pv9(ov9Var);
        }
        zzgrVar = (zzgr) this.zza;
        q5h.b(obj);
        this.zza = null;
        this.zzb = 2;
    }
}
