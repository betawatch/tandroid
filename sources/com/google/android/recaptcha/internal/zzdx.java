package com.google.android.recaptcha.internal;

import android.app.Application;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzdx extends bzb implements o15 {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdx(Application application, String str, long j, v13 v13Var) {
        super(2, v13Var);
        this.zzb = application;
        this.zzc = str;
        this.zzd = j;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        return new zzdx(this.zzb, this.zzc, this.zzd, v13Var);
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdx) create((q23) obj, (v13) obj2)).invokeSuspend(etc.a);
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
        long j = this.zzd;
        this.zza = 1;
        Object zzb = zzdz.zzb(application, str, j, this);
        r23 r23Var = r23.a;
        return zzb == r23Var ? r23Var : zzb;
    }
}
