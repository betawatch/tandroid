package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
final class zzb extends spb implements ew4 {
    int zza;
    final /* synthetic */ zzg zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzb(zzg zzgVar, String str, long j, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzb = zzgVar;
        this.zzc = str;
        this.zzd = j;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        zzb zzbVar = new zzb(this.zzb, this.zzc, this.zzd, qz2Var);
        zzbVar.zze = obj;
        return zzbVar;
    }

    @Override // ew4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzb) create((zzhk) obj, (qz2) obj2)).invokeSuspend(fjc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r12 != r4) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
    
        if (r12 != r4) goto L23;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        int i = this.zza;
        m03 m03Var = m03.a;
        try {
        } catch (Exception unused) {
            zzg zzgVar = this.zzb;
            String str = this.zzc;
            this.zze = null;
            this.zza = 3;
            obj = zzgVar.zza(str, this);
        }
        if (i == 0) {
            q8f.b(obj);
            zzhkVar = (zzhk) this.zze;
            zzg zzgVar2 = this.zzb;
            String str2 = this.zzc;
            long j = this.zzd;
            this.zze = zzhkVar;
            this.zza = 1;
            zzhf zzhfVar = new zzhf(zzgVar2.zzj(), new zzf(j, zzgVar2, str2, null), null);
            if (zzhfVar != m03Var) {
                obj = zzhfVar;
            }
            return m03Var;
        }
        if (i != 1) {
            if (i != 2) {
                q8f.b(obj);
                return new zm9(obj);
            }
            q8f.b(obj);
            obj = (zzxx) obj;
            return new zm9(obj);
        }
        zzhkVar = (zzhk) this.zze;
        q8f.b(obj);
        this.zze = null;
        this.zza = 2;
        obj = ((zzhf) obj).zza(zzhkVar, this);
    }
}
