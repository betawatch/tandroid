package com.google.android.recaptcha.internal;

import android.app.Application;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
final class zzdx extends lsb implements ow4 {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdx(Application application, String str, long j, nz2 nz2Var) {
        super(2, nz2Var);
        this.zzb = application;
        this.zzc = str;
        this.zzd = j;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        return new zzdx(this.zzb, this.zzc, this.zzd, nz2Var);
    }

    @Override // ow4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdx) create((i03) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        jcf.b(obj);
        if (i != 0) {
            return obj;
        }
        Application application = this.zzb;
        String str = this.zzc;
        long j = this.zzd;
        this.zza = 1;
        Object zzb = zzdz.zzb(application, str, j, this);
        j03 j03Var = j03.a;
        return zzb == j03Var ? j03Var : zzb;
    }
}
