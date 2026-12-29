package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class zzer extends lqb implements lx4 {
    int zza;
    final /* synthetic */ zzfp zzb;
    final /* synthetic */ zzye zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzer(zzfp zzfpVar, zzye zzyeVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzfpVar;
        this.zzc = zzyeVar;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzer(this.zzb, this.zzc, wy2Var);
    }

    @Override // lx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzer) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        try {
            if (this.zza != 0) {
                wzh.b(obj);
            } else {
                wzh.b(obj);
                zzfp zzfpVar = this.zzb;
                zzif zzj = zzfp.zzj(zzfpVar);
                zzcy zzg = zzfp.zzg(zzfpVar);
                zzye zzyeVar = this.zzc;
                this.zza = 1;
                obj = zzj.zzb(zzg, zzyeVar, this);
                sz2 sz2Var = sz2.a;
                if (obj == sz2Var) {
                    return sz2Var;
                }
            }
            return (zzyg) obj;
        } catch (Exception e) {
            throw zzfp.zzd(this.zzb, e);
        }
    }
}
