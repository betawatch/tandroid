package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class zzew extends sdb implements bt4 {
    Object zza;
    int zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzfp zzd;
    final /* synthetic */ zzgr zze;
    final /* synthetic */ zzye zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzew(long j, zzfp zzfpVar, zzgr zzgrVar, zzye zzyeVar, iw2 iw2Var) {
        super(2, iw2Var);
        this.zzc = j;
        this.zzd = zzfpVar;
        this.zze = zzgrVar;
        this.zzf = zzyeVar;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        return new zzew(this.zzc, this.zzd, this.zze, this.zzf, iw2Var);
    }

    @Override // bt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzew) create((cx2) obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    @Override // hh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        j99 j99Var;
        j99 j99Var2;
        long j;
        zzev zzevVar;
        Object zzc;
        zzcg zzcgVar;
        if (this.zzb != 0) {
            j99Var2 = (j99) this.zza;
            try {
                d8i.b(obj);
                zzc = obj;
            } catch (Exception e) {
                e = e;
                zzcgVar = (zzcg) j99Var2.a;
                if (zzcgVar != null) {
                    throw zzfp.zzd(this.zzd, e);
                }
                throw zzcgVar;
            }
        } else {
            d8i.b(obj);
            j99 j99Var3 = new j99();
            try {
                j = this.zzc;
                zzevVar = new zzev(this.zze, this.zzd, this.zzf, j99Var3, null);
                j99Var = j99Var3;
            } catch (Exception e2) {
                e = e2;
                j99Var = j99Var3;
            }
            try {
                this.zza = j99Var;
                this.zzb = 1;
                zzc = zzcx.zzc(j, 20, 100L, 1000L, 2.0d, zzevVar, this);
                dx2 dx2Var = dx2.a;
                if (zzc == dx2Var) {
                    return dx2Var;
                }
                j99Var2 = j99Var;
            } catch (Exception e3) {
                e = e3;
                j99Var2 = j99Var;
                zzcgVar = (zzcg) j99Var2.a;
                if (zzcgVar != null) {
                }
            }
        }
        return (zzyg) zzc;
    }
}
