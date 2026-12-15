package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
final class zzev extends fqb implements vv4 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ zzfp zzd;
    final /* synthetic */ zzye zze;
    final /* synthetic */ rh9 zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzev(zzgr zzgrVar, zzfp zzfpVar, zzye zzyeVar, rh9 rh9Var, qz2 qz2Var) {
        super(1, qz2Var);
        this.zzc = zzgrVar;
        this.zzd = zzfpVar;
        this.zze = zzyeVar;
        this.zzf = rh9Var;
    }

    @Override // yg0
    public final qz2 create(qz2 qz2Var) {
        return new zzev(this.zzc, this.zzd, this.zze, this.zzf, qz2Var);
    }

    @Override // vv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzev) create((qz2) obj)).invokeSuspend(qjc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        if (r6 != r3) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
    
        if (r6 != r3) goto L13;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzgr zzgrVar;
        int i = this.zzb;
        m03 m03Var = m03.a;
        try {
            if (i == 0) {
                e9f.b(obj);
                zzgrVar = this.zzc;
                zzfp zzfpVar = this.zzd;
                zzye zzyeVar = this.zze;
                this.zza = zzgrVar;
                this.zzb = 1;
                obj = new zzhf(48, new zzes(zzfpVar, zzyeVar, null), null);
            } else {
                if (i != 1) {
                    e9f.b(obj);
                    return (zzyg) obj;
                }
                zzgrVar = (zzgr) this.zza;
                e9f.b(obj);
            }
            this.zza = null;
            this.zzb = 2;
            obj = ((zzhf) obj).zza(zzgrVar.zza(), this);
        } catch (zzcg e) {
            this.zzf.a = e;
            throw e;
        }
    }
}
