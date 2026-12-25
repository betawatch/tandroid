package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzfo extends bzb implements o15 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzfp zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfo(long j, zzfp zzfpVar, v13 v13Var) {
        super(2, v13Var);
        this.zzb = j;
        this.zzc = zzfpVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        zzfo zzfoVar = new zzfo(this.zzb, this.zzc, v13Var);
        zzfoVar.zzd = obj;
        return zzfoVar;
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfo) create((zzgr) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        zzcg zzt;
        zzcg zzt2;
        zzcg zzt3;
        try {
            if (this.zza != 0) {
                blf.b(obj);
            } else {
                blf.b(obj);
                zzgr zzgrVar = (zzgr) this.zzd;
                long j = this.zzb;
                zzfn zzfnVar = new zzfn(zzgrVar, this.zzc, null);
                this.zza = 1;
                obj = qof.a(j, zzfnVar, this);
                r23 r23Var = r23.a;
                if (obj == r23Var) {
                    return r23Var;
                }
            }
            return (zzxn) obj;
        } catch (ccc e) {
            zzt3 = this.zzc.zzt(e, new zzcg(zzce.zzc, zzcd.zzb, e.getMessage(), null, 8, null));
            throw zzt3;
        } catch (zzcg e2) {
            if (!n46.a(e2.zzb(), zzce.zzc)) {
                throw e2;
            }
            zzt2 = this.zzc.zzt(e2, e2);
            throw zzt2;
        } catch (Exception e3) {
            zzt = this.zzc.zzt(e3, new zzcg(zzce.zzc, zzcd.zzaz, e3.getMessage(), null, 8, null));
            throw zzt;
        }
    }
}
