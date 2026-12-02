package com.google.android.recaptcha.internal;

import android.app.Application;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
final class zzdx extends ulb implements av4 {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdx(Application application, String str, long j, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = application;
        this.zzc = str;
        this.zzd = j;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzdx(this.zzb, this.zzc, this.zzd, wy2Var);
    }

    @Override // av4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdx) create((rz2) obj, (wy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        k4f.b(obj);
        if (i != 0) {
            return obj;
        }
        Application application = this.zzb;
        String str = this.zzc;
        long j = this.zzd;
        this.zza = 1;
        Object zzb = zzdz.zzb(application, str, j, this);
        sz2 sz2Var = sz2.a;
        return zzb == sz2Var ? sz2Var : zzb;
    }
}
