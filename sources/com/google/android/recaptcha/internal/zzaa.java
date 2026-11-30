package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class zzaa extends vjb implements kt4 {
    final /* synthetic */ zzad zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaa(zzad zzadVar, kx2 kx2Var) {
        super(2, kx2Var);
        this.zza = zzadVar;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        return new zzaa(this.zza, kx2Var);
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaa) create((zzhk) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        e2f.b(obj);
        zzad zzadVar = this.zza;
        String zza = zzad.zzb(zzadVar).zza();
        zzyu zzf = zzyx.zzf();
        zzyv zzf2 = zzyw.zzf();
        zzf2.zzw(zza);
        zzf.zze(dm2.a(zzf2.zzk()));
        return zzas.zzb(zzadVar, (zzyx) zzf.zzk());
    }
}
