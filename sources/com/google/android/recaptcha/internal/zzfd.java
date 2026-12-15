package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
final class zzfd extends fqb implements jw4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzfp zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfd(long j, zzfp zzfpVar, zzxn zzxnVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzb = j;
        this.zzc = zzfpVar;
        this.zzd = zzxnVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        zzfd zzfdVar = new zzfd(this.zzb, this.zzc, this.zzd, qz2Var);
        zzfdVar.zze = obj;
        return zzfdVar;
    }

    @Override // jw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfd) create((zzhk) obj, (qz2) obj2)).invokeSuspend(qjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        try {
            if (this.zza != 0) {
                e9f.b(obj);
            } else {
                e9f.b(obj);
                zzhk zzhkVar = (zzhk) this.zze;
                long j = this.zzb;
                zzfc zzfcVar = new zzfc(zzhkVar, this.zzc, this.zzd, j, null);
                this.zza = 1;
                Object a = ubf.a(j, zzfcVar, this);
                m03 m03Var = m03.a;
                if (a == m03Var) {
                    return m03Var;
                }
            }
            return qjc.a;
        } catch (zzcg e) {
            throw e;
        } catch (y2c e2) {
            throw new zzcg(zzce.zzb, zzcd.zzb, e2.getMessage(), null, 8, null);
        } catch (Exception e3) {
            throw new zzcg(zzce.zzb, zzcd.zzap, e3.getMessage(), null, 8, null);
        }
    }
}
