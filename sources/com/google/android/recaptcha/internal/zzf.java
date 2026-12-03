package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
final class zzf extends ulb implements av4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzg zzc;
    final /* synthetic */ String zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzf(long j, zzg zzgVar, String str, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = j;
        this.zzc = zzgVar;
        this.zzd = str;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzf zzfVar = new zzf(this.zzb, this.zzc, this.zzd, wy2Var);
        zzfVar.zze = obj;
        return zzfVar;
    }

    @Override // av4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzf) create((zzgr) obj, (wy2) obj2)).invokeSuspend(gfc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        if (r0 != r6) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0064, code lost:
    
        return r6;
     */
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        int i = this.zza;
        sz2 sz2Var = sz2.a;
        try {
            if (i == 0) {
                k4f.b(obj);
                zzgr zzgrVar = (zzgr) this.zze;
                long j = this.zzb;
                zze zzeVar = new zze(zzgrVar, this.zzc, this.zzd, null);
                this.zza = 1;
                a = c7f.a(j, zzeVar, this);
            } else {
                if (i != 1) {
                    zzcg zzcgVar = (zzcg) this.zze;
                    k4f.b(obj);
                    throw zzcgVar;
                }
                k4f.b(obj);
                a = obj;
            }
            Object obj2 = ((sj9) a).a;
            k4f.b(obj2);
            return (zzxx) obj2;
        } catch (Exception e) {
            zzcg zza = zzh.zza(e, new zzcg(zzce.zzb, zzcd.zzaa, e.getMessage(), null, 8, null));
            zzg zzgVar = this.zzc;
            String str = this.zzd;
            long j2 = this.zzb;
            this.zze = zza;
            this.zza = 2;
            if (zzgVar.zze(str, j2, e, this) != sz2Var) {
                throw zza;
            }
        }
    }
}
