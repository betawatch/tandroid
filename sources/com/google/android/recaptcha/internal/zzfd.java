package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class zzfd extends vjb implements kt4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzfp zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfd(long j, zzfp zzfpVar, zzxn zzxnVar, kx2 kx2Var) {
        super(2, kx2Var);
        this.zzb = j;
        this.zzc = zzfpVar;
        this.zzd = zzxnVar;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        zzfd zzfdVar = new zzfd(this.zzb, this.zzc, this.zzd, kx2Var);
        zzfdVar.zze = obj;
        return zzfdVar;
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfd) create((zzhk) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        try {
            if (this.zza != 0) {
                e2f.b(obj);
            } else {
                e2f.b(obj);
                zzhk zzhkVar = (zzhk) this.zze;
                long j = this.zzb;
                zzfc zzfcVar = new zzfc(zzhkVar, this.zzc, this.zzd, j, null);
                this.zza = 1;
                Object a = x4f.a(j, zzfcVar, this);
                gy2 gy2Var = gy2.a;
                if (a == gy2Var) {
                    return gy2Var;
                }
            }
            return edc.a;
        } catch (zzcg e) {
            throw e;
        } catch (jwb e2) {
            throw new zzcg(zzce.zzb, zzcd.zzb, e2.getMessage(), null, 8, null);
        } catch (Exception e3) {
            throw new zzcg(zzce.zzb, zzcd.zzap, e3.getMessage(), null, 8, null);
        }
    }
}
