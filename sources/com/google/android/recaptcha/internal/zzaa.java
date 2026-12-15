package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
final class zzaa extends fqb implements jw4 {
    final /* synthetic */ zzad zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaa(zzad zzadVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.zza = zzadVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new zzaa(this.zza, qz2Var);
    }

    @Override // jw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaa) create((zzhk) obj, (qz2) obj2)).invokeSuspend(qjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        e9f.b(obj);
        zzad zzadVar = this.zza;
        String zza = zzad.zzb(zzadVar).zza();
        zzyu zzf = zzyx.zzf();
        zzyv zzf2 = zzyw.zzf();
        zzf2.zzw(zza);
        zzf.zze(fo2.a(zzf2.zzk()));
        return zzas.zzb(zzadVar, (zzyx) zzf.zzk());
    }
}
