package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class zzew extends yib implements kt4 {
    Object zza;
    int zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzfp zzd;
    final /* synthetic */ zzgr zze;
    final /* synthetic */ zzye zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzew(long j, zzfp zzfpVar, zzgr zzgrVar, zzye zzyeVar, fy2 fy2Var) {
        super(2, fy2Var);
        this.zzc = j;
        this.zzd = zzfpVar;
        this.zze = zzgrVar;
        this.zzf = zzyeVar;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        return new zzew(this.zzc, this.zzd, this.zze, this.zzf, fy2Var);
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzew) create((az2) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    @Override // qg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        hb9 hb9Var;
        hb9 hb9Var2;
        long j;
        zzev zzevVar;
        Object zzc;
        zzcg zzcgVar;
        if (this.zzb != 0) {
            hb9Var2 = (hb9) this.zza;
            try {
                w0f.b(obj);
                zzc = obj;
            } catch (Exception e) {
                e = e;
                zzcgVar = (zzcg) hb9Var2.a;
                if (zzcgVar != null) {
                    throw zzfp.zzd(this.zzd, e);
                }
                throw zzcgVar;
            }
        } else {
            w0f.b(obj);
            hb9 hb9Var3 = new hb9();
            try {
                j = this.zzc;
                zzevVar = new zzev(this.zze, this.zzd, this.zzf, hb9Var3, null);
                hb9Var = hb9Var3;
            } catch (Exception e2) {
                e = e2;
                hb9Var = hb9Var3;
            }
            try {
                this.zza = hb9Var;
                this.zzb = 1;
                zzc = zzcx.zzc(j, 20, 100L, 1000L, 2.0d, zzevVar, this);
                bz2 bz2Var = bz2.a;
                if (zzc == bz2Var) {
                    return bz2Var;
                }
                hb9Var2 = hb9Var;
            } catch (Exception e3) {
                e = e3;
                hb9Var2 = hb9Var;
                zzcgVar = (zzcg) hb9Var2.a;
                if (zzcgVar != null) {
                }
            }
        }
        return (zzyg) zzc;
    }
}
