package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzen extends ajb implements vu4 {
    int zza;
    final /* synthetic */ zzeq zzb;
    final /* synthetic */ RecaptchaAction zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzen(zzeq zzeqVar, RecaptchaAction recaptchaAction, long j, hx2 hx2Var) {
        super(2, hx2Var);
        this.zzb = zzeqVar;
        this.zzc = recaptchaAction;
        this.zzd = j;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        return new zzen(this.zzb, this.zzc, this.zzd, hx2Var);
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzen) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        Object zze;
        int i = this.zza;
        x7i.b(obj);
        if (i != 0) {
            zze = ((pi9) obj).a;
        } else {
            zzeq zzeqVar = this.zzb;
            RecaptchaAction recaptchaAction = this.zzc;
            long j = this.zzd;
            this.zza = 1;
            zze = zzeqVar.zze(recaptchaAction, j, this);
            dy2 dy2Var = dy2.a;
            if (zze == dy2Var) {
                return dy2Var;
            }
        }
        x7i.b(zze);
        return zze;
    }
}
