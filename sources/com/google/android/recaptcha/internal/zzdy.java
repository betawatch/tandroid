package com.google.android.recaptcha.internal;

import android.app.Application;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzdy extends bzb implements o15 {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdy(Application application, String str, v13 v13Var) {
        super(2, v13Var);
        this.zzb = application;
        this.zzc = str;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        return new zzdy(this.zzb, this.zzc, v13Var);
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdy) create((q23) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        blf.b(obj);
        if (i != 0) {
            return obj;
        }
        Application application = this.zzb;
        String str = this.zzc;
        this.zza = 1;
        Object zzd = zzdz.zzd(application, str, this);
        r23 r23Var = r23.a;
        return zzd == r23Var ? r23Var : zzd;
    }
}
