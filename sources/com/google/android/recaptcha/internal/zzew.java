package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
final class zzew extends fqb implements jw4 {
    Object zza;
    int zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzfp zzd;
    final /* synthetic */ zzgr zze;
    final /* synthetic */ zzye zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzew(long j, zzfp zzfpVar, zzgr zzgrVar, zzye zzyeVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzc = j;
        this.zzd = zzfpVar;
        this.zze = zzgrVar;
        this.zzf = zzyeVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new zzew(this.zzc, this.zzd, this.zze, this.zzf, qz2Var);
    }

    @Override // jw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzew) create((l03) obj, (qz2) obj2)).invokeSuspend(qjc.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        rh9 rh9Var;
        rh9 rh9Var2;
        long j;
        zzev zzevVar;
        Object zzc;
        zzcg zzcgVar;
        if (this.zzb != 0) {
            rh9Var2 = (rh9) this.zza;
            try {
                e9f.b(obj);
                zzc = obj;
            } catch (Exception e) {
                e = e;
                zzcgVar = (zzcg) rh9Var2.a;
                if (zzcgVar != null) {
                    throw zzfp.zzd(this.zzd, e);
                }
                throw zzcgVar;
            }
        } else {
            e9f.b(obj);
            rh9 rh9Var3 = new rh9();
            try {
                j = this.zzc;
                zzevVar = new zzev(this.zze, this.zzd, this.zzf, rh9Var3, null);
                rh9Var = rh9Var3;
            } catch (Exception e2) {
                e = e2;
                rh9Var = rh9Var3;
            }
            try {
                this.zza = rh9Var;
                this.zzb = 1;
                zzc = zzcx.zzc(j, 20, 100L, 1000L, 2.0d, zzevVar, this);
                m03 m03Var = m03.a;
                if (zzc == m03Var) {
                    return m03Var;
                }
                rh9Var2 = rh9Var;
            } catch (Exception e3) {
                e = e3;
                rh9Var2 = rh9Var;
                zzcgVar = (zzcg) rh9Var2.a;
                if (zzcgVar != null) {
                }
            }
        }
        return (zzyg) zzc;
    }
}
