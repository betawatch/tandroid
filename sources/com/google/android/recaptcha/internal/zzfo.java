package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
final class zzfo extends lob implements tv4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzfp zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfo(long j, zzfp zzfpVar, gz2 gz2Var) {
        super(2, gz2Var);
        this.zzb = j;
        this.zzc = zzfpVar;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        zzfo zzfoVar = new zzfo(this.zzb, this.zzc, gz2Var);
        zzfoVar.zzd = obj;
        return zzfoVar;
    }

    @Override // tv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfo) create((zzgr) obj, (gz2) obj2)).invokeSuspend(whc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        zzcg zzt;
        zzcg zzt2;
        zzcg zzt3;
        try {
            if (this.zza != 0) {
                f7f.b(obj);
            } else {
                f7f.b(obj);
                zzgr zzgrVar = (zzgr) this.zzd;
                long j = this.zzb;
                zzfn zzfnVar = new zzfn(zzgrVar, this.zzc, null);
                this.zza = 1;
                obj = v9f.a(j, zzfnVar, this);
                c03 c03Var = c03.a;
                if (obj == c03Var) {
                    return c03Var;
                }
            }
            return (zzxn) obj;
        } catch (a1c e) {
            zzt3 = this.zzc.zzt(e, new zzcg(zzce.zzc, zzcd.zzb, e.getMessage(), null, 8, null));
            throw zzt3;
        } catch (zzcg e2) {
            if (!hx5.a(e2.zzb(), zzce.zzc)) {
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
