package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzfd extends bzb implements o15 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzfp zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfd(long j, zzfp zzfpVar, zzxn zzxnVar, v13 v13Var) {
        super(2, v13Var);
        this.zzb = j;
        this.zzc = zzfpVar;
        this.zzd = zzxnVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        zzfd zzfdVar = new zzfd(this.zzb, this.zzc, this.zzd, v13Var);
        zzfdVar.zze = obj;
        return zzfdVar;
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfd) create((zzhk) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        try {
            if (this.zza != 0) {
                blf.b(obj);
            } else {
                blf.b(obj);
                zzhk zzhkVar = (zzhk) this.zze;
                long j = this.zzb;
                zzfc zzfcVar = new zzfc(zzhkVar, this.zzc, this.zzd, j, null);
                this.zza = 1;
                Object a = qof.a(j, zzfcVar, this);
                r23 r23Var = r23.a;
                if (a == r23Var) {
                    return r23Var;
                }
            }
            return etc.a;
        } catch (ccc e) {
            throw new zzcg(zzce.zzb, zzcd.zzb, e.getMessage(), null, 8, null);
        } catch (zzcg e2) {
            throw e2;
        } catch (Exception e3) {
            throw new zzcg(zzce.zzb, zzcd.zzap, e3.getMessage(), null, 8, null);
        }
    }
}
