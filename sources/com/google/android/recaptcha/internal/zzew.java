package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzew extends bzb implements o15 {
    Object zza;
    int zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzfp zzd;
    final /* synthetic */ zzgr zze;
    final /* synthetic */ zzye zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzew(long j, zzfp zzfpVar, zzgr zzgrVar, zzye zzyeVar, v13 v13Var) {
        super(2, v13Var);
        this.zzc = j;
        this.zzd = zzfpVar;
        this.zze = zzgrVar;
        this.zzf = zzyeVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        return new zzew(this.zzc, this.zzd, this.zze, this.zzf, v13Var);
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzew) create((q23) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        fp9 fp9Var;
        fp9 fp9Var2;
        long j;
        zzev zzevVar;
        Object zzc;
        zzcg zzcgVar;
        if (this.zzb != 0) {
            fp9Var2 = (fp9) this.zza;
            try {
                blf.b(obj);
                zzc = obj;
            } catch (Exception e) {
                e = e;
                zzcgVar = (zzcg) fp9Var2.a;
                if (zzcgVar != null) {
                    throw zzfp.zzd(this.zzd, e);
                }
                throw zzcgVar;
            }
        } else {
            blf.b(obj);
            fp9 fp9Var3 = new fp9();
            try {
                j = this.zzc;
                zzevVar = new zzev(this.zze, this.zzd, this.zzf, fp9Var3, null);
                fp9Var = fp9Var3;
            } catch (Exception e2) {
                e = e2;
                fp9Var = fp9Var3;
            }
            try {
                this.zza = fp9Var;
                this.zzb = 1;
                zzc = zzcx.zzc(j, 20, 100L, 1000L, 2.0d, zzevVar, this);
                r23 r23Var = r23.a;
                if (zzc == r23Var) {
                    return r23Var;
                }
                fp9Var2 = fp9Var;
            } catch (Exception e3) {
                e = e3;
                fp9Var2 = fp9Var;
                zzcgVar = (zzcg) fp9Var2.a;
                if (zzcgVar != null) {
                }
            }
        }
        return (zzyg) zzc;
    }
}
