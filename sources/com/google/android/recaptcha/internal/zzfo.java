package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
final class zzfo extends hnb implements jv4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzfp zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfo(long j, zzfp zzfpVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = j;
        this.zzc = zzfpVar;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzfo zzfoVar = new zzfo(this.zzb, this.zzc, wy2Var);
        zzfoVar.zzd = obj;
        return zzfoVar;
    }

    @Override // jv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfo) create((zzgr) obj, (wy2) obj2)).invokeSuspend(vgc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        zzcg zzt;
        zzcg zzt2;
        zzcg zzt3;
        try {
            if (this.zza != 0) {
                e6f.b(obj);
            } else {
                e6f.b(obj);
                zzgr zzgrVar = (zzgr) this.zzd;
                long j = this.zzb;
                zzfn zzfnVar = new zzfn(zzgrVar, this.zzc, null);
                this.zza = 1;
                obj = t8f.a(j, zzfnVar, this);
                sz2 sz2Var = sz2.a;
                if (obj == sz2Var) {
                    return sz2Var;
                }
            }
            return (zzxn) obj;
        } catch (zzcg e) {
            if (!yv5.a(e.zzb(), zzce.zzc)) {
                throw e;
            }
            zzt3 = this.zzc.zzt(e, e);
            throw zzt3;
        } catch (zzb e2) {
            zzt2 = this.zzc.zzt(e2, new zzcg(zzce.zzc, zzcd.zzb, e2.getMessage(), null, 8, null));
            throw zzt2;
        } catch (Exception e3) {
            zzt = this.zzc.zzt(e3, new zzcg(zzce.zzc, zzcd.zzaz, e3.getMessage(), null, 8, null));
            throw zzt;
        }
    }
}
