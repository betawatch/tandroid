package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class zzem extends yib implements kt4 {
    int zza;
    final /* synthetic */ zzeq zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ RecaptchaAction zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzem(zzeq zzeqVar, long j, RecaptchaAction recaptchaAction, fy2 fy2Var) {
        super(2, fy2Var);
        this.zzb = zzeqVar;
        this.zzc = j;
        this.zzd = recaptchaAction;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        zzem zzemVar = new zzem(this.zzb, this.zzc, this.zzd, fy2Var);
        zzemVar.zze = obj;
        return zzemVar;
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzem) create((zzhh) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        w0f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhh zzhhVar = (zzhh) this.zze;
        zzel zzelVar = new zzel(this.zzb, this.zzc, this.zzd, null);
        this.zza = 1;
        Object zza = zzhj.zza(zzhhVar, zzelVar, this);
        bz2 bz2Var = bz2.a;
        return zza == bz2Var ? bz2Var : zza;
    }
}
