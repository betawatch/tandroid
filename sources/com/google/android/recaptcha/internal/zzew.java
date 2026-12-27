package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzew extends b0c implements k15 {
    Object zza;
    int zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzfp zzd;
    final /* synthetic */ zzgr zze;
    final /* synthetic */ zzye zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzew(long j, zzfp zzfpVar, zzgr zzgrVar, zzye zzyeVar, p13 p13Var) {
        super(2, p13Var);
        this.zzc = j;
        this.zzd = zzfpVar;
        this.zze = zzgrVar;
        this.zzf = zzyeVar;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        return new zzew(this.zzc, this.zzd, this.zze, this.zzf, p13Var);
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzew) create((k23) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zp9 zp9Var;
        zp9 zp9Var2;
        long j;
        zzev zzevVar;
        Object zzc;
        zzcg zzcgVar;
        if (this.zzb != 0) {
            zp9Var2 = (zp9) this.zza;
            try {
                q5h.b(obj);
                zzc = obj;
            } catch (Exception e) {
                e = e;
                zzcgVar = (zzcg) zp9Var2.a;
                if (zzcgVar != null) {
                    throw zzfp.zzd(this.zzd, e);
                }
                throw zzcgVar;
            }
        } else {
            q5h.b(obj);
            zp9 zp9Var3 = new zp9();
            try {
                j = this.zzc;
                zzevVar = new zzev(this.zze, this.zzd, this.zzf, zp9Var3, null);
                zp9Var = zp9Var3;
            } catch (Exception e2) {
                e = e2;
                zp9Var = zp9Var3;
            }
            try {
                this.zza = zp9Var;
                this.zzb = 1;
                zzc = zzcx.zzc(j, 20, 100L, 1000L, 2.0d, zzevVar, this);
                l23 l23Var = l23.a;
                if (zzc == l23Var) {
                    return l23Var;
                }
                zp9Var2 = zp9Var;
            } catch (Exception e3) {
                e = e3;
                zp9Var2 = zp9Var;
                zzcgVar = (zzcg) zp9Var2.a;
                if (zzcgVar != null) {
                }
            }
        }
        return (zzyg) zzc;
    }
}
