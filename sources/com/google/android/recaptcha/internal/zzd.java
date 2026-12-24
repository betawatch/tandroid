package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzd extends i0c implements q15 {
    int zza;
    final /* synthetic */ zzg zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzd(zzg zzgVar, long j, zzxn zzxnVar, x13 x13Var) {
        super(2, x13Var);
        this.zzb = zzgVar;
        this.zzc = j;
        this.zzd = zzxnVar;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        zzd zzdVar = new zzd(this.zzb, this.zzc, this.zzd, x13Var);
        zzdVar.zze = obj;
        return zzdVar;
    }

    @Override // q15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzd) create((zzgr) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
    
        if (r11 != r4) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
    
        if (r11 == r4) goto L22;
     */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        nuc nucVar = nuc.a;
        t23 t23Var = t23.a;
        try {
        } catch (Exception e) {
            zzg zzgVar = this.zzb;
            zzgVar.zza = false;
            this.zza = 2;
            obj = zzgVar.zzf(e, this);
        }
        if (i == 0) {
            jmf.b(obj);
            zzgr zzgrVar = (zzgr) this.zze;
            zzg zzgVar2 = this.zzb;
            if (zzgVar2.zzi()) {
                return nucVar;
            }
            long j = this.zzc;
            zzc zzcVar = new zzc(zzgrVar, zzgVar2, this.zzd, null);
            this.zza = 1;
            obj = wpf.a(j, zzcVar, this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    zzcg zzcgVar = (zzcg) this.zze;
                    jmf.b(obj);
                    throw zzcgVar;
                }
                jmf.b(obj);
                zzg zzgVar3 = this.zzb;
                zzcg zzcgVar2 = (zzcg) obj;
                this.zze = zzcgVar2;
                this.zza = 3;
                if (zzgVar3.zzc(zzcgVar2, this) != t23Var) {
                    throw zzcgVar2;
                }
                return t23Var;
            }
            jmf.b(obj);
        }
        jmf.b(((uv9) obj).a);
        this.zzb.zza = true;
        return nucVar;
    }
}
