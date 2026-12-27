package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzen extends uyb implements j15 {
    int zza;
    final /* synthetic */ zzeq zzb;
    final /* synthetic */ RecaptchaAction zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzen(zzeq zzeqVar, RecaptchaAction recaptchaAction, long j, o13 o13Var) {
        super(2, o13Var);
        this.zzb = zzeqVar;
        this.zzc = recaptchaAction;
        this.zzd = j;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        return new zzen(this.zzb, this.zzc, this.zzd, o13Var);
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzen) create((j23) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        Object zze;
        int i = this.zza;
        c4h.b(obj);
        if (i != 0) {
            zze = ((qu9) obj).a;
        } else {
            zzeq zzeqVar = this.zzb;
            RecaptchaAction recaptchaAction = this.zzc;
            long j = this.zzd;
            this.zza = 1;
            zze = zzeqVar.zze(recaptchaAction, j, this);
            k23 k23Var = k23.a;
            if (zze == k23Var) {
                return k23Var;
            }
        }
        c4h.b(zze);
        return zze;
    }
}
