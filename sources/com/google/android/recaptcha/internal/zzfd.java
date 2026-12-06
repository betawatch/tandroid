package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class zzfd extends pnb implements ov4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzfp zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfd(long j, zzfp zzfpVar, zzxn zzxnVar, bz2 bz2Var) {
        super(2, bz2Var);
        this.zzb = j;
        this.zzc = zzfpVar;
        this.zzd = zzxnVar;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        zzfd zzfdVar = new zzfd(this.zzb, this.zzc, this.zzd, bz2Var);
        zzfdVar.zze = obj;
        return zzfdVar;
    }

    @Override // ov4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfd) create((zzhk) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        try {
            if (this.zza != 0) {
                i6f.b(obj);
            } else {
                i6f.b(obj);
                zzhk zzhkVar = (zzhk) this.zze;
                long j = this.zzb;
                zzfc zzfcVar = new zzfc(zzhkVar, this.zzc, this.zzd, j, null);
                this.zza = 1;
                Object a = y8f.a(j, zzfcVar, this);
                xz2 xz2Var = xz2.a;
                if (a == xz2Var) {
                    return xz2Var;
                }
            }
            return chc.a;
        } catch (zzcg e) {
            throw e;
        } catch (g0c e2) {
            throw new zzcg(zzce.zzb, zzcd.zzb, e2.getMessage(), null, 8, null);
        } catch (Exception e3) {
            throw new zzcg(zzce.zzb, zzcd.zzap, e3.getMessage(), null, 8, null);
        }
    }
}
