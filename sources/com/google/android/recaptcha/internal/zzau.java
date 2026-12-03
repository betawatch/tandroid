package com.google.android.recaptcha.internal;

import android.os.Build;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
final class zzau extends tlb implements zu4 {
    final /* synthetic */ zzav zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzau(zzav zzavVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zza = zzavVar;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzau(this.zza, wy2Var);
    }

    @Override // zu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzau) create((zzhk) obj, (wy2) obj2)).invokeSuspend(ffc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        j4f.b(obj);
        zzav zzavVar = this.zza;
        int i = Build.VERSION.SDK_INT;
        zzyu zzf = zzyx.zzf();
        zzyv zzf2 = zzyw.zzf();
        zzf2.zzw(String.valueOf(i));
        zzf.zze(kn2.a(zzf2.zzk()));
        return zzas.zzb(zzavVar, (zzyx) zzf.zzk());
    }
}
