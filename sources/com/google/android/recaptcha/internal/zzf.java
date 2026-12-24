package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzf extends i0c implements q15 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzg zzc;
    final /* synthetic */ String zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzf(long j, zzg zzgVar, String str, x13 x13Var) {
        super(2, x13Var);
        this.zzb = j;
        this.zzc = zzgVar;
        this.zzd = str;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        zzf zzfVar = new zzf(this.zzb, this.zzc, this.zzd, x13Var);
        zzfVar.zze = obj;
        return zzfVar;
    }

    @Override // q15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzf) create((zzgr) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        if (r0 != r6) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0064, code lost:
    
        return r6;
     */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        int i = this.zza;
        t23 t23Var = t23.a;
        try {
            if (i == 0) {
                jmf.b(obj);
                zzgr zzgrVar = (zzgr) this.zze;
                long j = this.zzb;
                zze zzeVar = new zze(zzgrVar, this.zzc, this.zzd, null);
                this.zza = 1;
                a = wpf.a(j, zzeVar, this);
            } else {
                if (i != 1) {
                    zzcg zzcgVar = (zzcg) this.zze;
                    jmf.b(obj);
                    throw zzcgVar;
                }
                jmf.b(obj);
                a = obj;
            }
            Object obj2 = ((uv9) a).a;
            jmf.b(obj2);
            return (zzxx) obj2;
        } catch (Exception e) {
            zzcg zza = zzh.zza(e, new zzcg(zzce.zzb, zzcd.zzaa, e.getMessage(), null, 8, null));
            zzg zzgVar = this.zzc;
            String str = this.zzd;
            long j2 = this.zzb;
            this.zze = zza;
            this.zza = 2;
            if (zzgVar.zze(str, j2, e, this) != t23Var) {
                throw zza;
            }
        }
    }
}
