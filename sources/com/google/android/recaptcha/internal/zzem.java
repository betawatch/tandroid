package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzem extends i0c implements q15 {
    int zza;
    final /* synthetic */ zzeq zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ RecaptchaAction zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzem(zzeq zzeqVar, long j, RecaptchaAction recaptchaAction, x13 x13Var) {
        super(2, x13Var);
        this.zzb = zzeqVar;
        this.zzc = j;
        this.zzd = recaptchaAction;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        zzem zzemVar = new zzem(this.zzb, this.zzc, this.zzd, x13Var);
        zzemVar.zze = obj;
        return zzemVar;
    }

    @Override // q15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzem) create((zzhh) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        jmf.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhh zzhhVar = (zzhh) this.zze;
        zzel zzelVar = new zzel(this.zzb, this.zzc, this.zzd, null);
        this.zza = 1;
        Object zza = zzhj.zza(zzhhVar, zzelVar, this);
        t23 t23Var = t23.a;
        return zza == t23Var ? t23Var : zza;
    }
}
