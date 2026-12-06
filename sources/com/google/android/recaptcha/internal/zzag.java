package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class zzag extends pnb implements ov4 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzag(zzaj zzajVar, String str, bz2 bz2Var) {
        super(2, bz2Var);
        this.zzb = zzajVar;
        this.zzc = str;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        zzag zzagVar = new zzag(this.zzb, this.zzc, bz2Var);
        zzagVar.zzd = obj;
        return zzagVar;
    }

    @Override // ov4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzag) create((zzhk) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        i6f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = cne.b(zzafVar, this);
        xz2 xz2Var = xz2.a;
        return b == xz2Var ? xz2Var : b;
    }
}
