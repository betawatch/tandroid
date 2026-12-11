package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzfo extends hob implements rv4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzfp zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfo(long j, zzfp zzfpVar, dz2 dz2Var) {
        super(2, dz2Var);
        this.zzb = j;
        this.zzc = zzfpVar;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        zzfo zzfoVar = new zzfo(this.zzb, this.zzc, dz2Var);
        zzfoVar.zzd = obj;
        return zzfoVar;
    }

    @Override // rv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfo) create((zzgr) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        zzcg zzt;
        zzcg zzt2;
        zzcg zzt3;
        try {
            if (this.zza != 0) {
                w6f.b(obj);
            } else {
                w6f.b(obj);
                zzgr zzgrVar = (zzgr) this.zzd;
                long j = this.zzb;
                zzfn zzfnVar = new zzfn(zzgrVar, this.zzc, null);
                this.zza = 1;
                obj = m9f.a(j, zzfnVar, this);
                zz2 zz2Var = zz2.a;
                if (obj == zz2Var) {
                    return zz2Var;
                }
            }
            return (zzxn) obj;
        } catch (zzcg e) {
            if (!fx5.a(e.zzb(), zzce.zzc)) {
                throw e;
            }
            zzt3 = this.zzc.zzt(e, e);
            throw zzt3;
        } catch (v0c e2) {
            zzt2 = this.zzc.zzt(e2, new zzcg(zzce.zzc, zzcd.zzb, e2.getMessage(), null, 8, null));
            throw zzt2;
        } catch (Exception e3) {
            zzt = this.zzc.zzt(e3, new zzcg(zzce.zzc, zzcd.zzaz, e3.getMessage(), null, 8, null));
            throw zzt;
        }
    }
}
