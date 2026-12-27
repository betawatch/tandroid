package com.google.android.recaptcha.internal;

import android.app.Application;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzdx extends uyb implements j15 {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdx(Application application, String str, long j, o13 o13Var) {
        super(2, o13Var);
        this.zzb = application;
        this.zzc = str;
        this.zzd = j;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        return new zzdx(this.zzb, this.zzc, this.zzd, o13Var);
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdx) create((j23) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        c4h.b(obj);
        if (i != 0) {
            return obj;
        }
        Application application = this.zzb;
        String str = this.zzc;
        long j = this.zzd;
        this.zza = 1;
        Object zzb = zzdz.zzb(application, str, j, this);
        k23 k23Var = k23.a;
        return zzb == k23Var ? k23Var : zzb;
    }
}
