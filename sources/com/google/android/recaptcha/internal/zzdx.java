package com.google.android.recaptcha.internal;

import android.app.Application;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
final class zzdx extends zpb implements gw4 {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdx(Application application, String str, long j, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzb = application;
        this.zzc = str;
        this.zzd = j;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new zzdx(this.zzb, this.zzc, this.zzd, qz2Var);
    }

    @Override // gw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdx) create((l03) obj, (qz2) obj2)).invokeSuspend(mjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        a9f.b(obj);
        if (i != 0) {
            return obj;
        }
        Application application = this.zzb;
        String str = this.zzc;
        long j = this.zzd;
        this.zza = 1;
        Object zzb = zzdz.zzb(application, str, j, this);
        m03 m03Var = m03.a;
        return zzb == m03Var ? m03Var : zzb;
    }
}
