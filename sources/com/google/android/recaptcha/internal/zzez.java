package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class zzez extends pnb implements ov4 {
    int zza;
    final /* synthetic */ zzfp zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzez(zzfp zzfpVar, bz2 bz2Var) {
        super(2, bz2Var);
        this.zzb = zzfpVar;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        zzez zzezVar = new zzez(this.zzb, bz2Var);
        zzezVar.zzc = obj;
        return zzezVar;
    }

    @Override // ov4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzez) create((zzhk) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        i6f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = (zzhk) this.zzc;
        zzfp zzfpVar = this.zzb;
        oz2 c = zzfp.zzf(zzfpVar).zza().c();
        zzey zzeyVar = new zzey(zzfpVar, zzhkVar, null);
        this.zza = 1;
        Object c2 = e3e.c(c, zzeyVar, this);
        xz2 xz2Var = xz2.a;
        return c2 == xz2Var ? xz2Var : c2;
    }
}
