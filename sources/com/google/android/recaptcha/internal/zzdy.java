package com.google.android.recaptcha.internal;

import android.app.Application;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzdy extends gyb implements l05 {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdy(Application application, String str, v03 v03Var) {
        super(2, v03Var);
        this.zzb = application;
        this.zzc = str;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        return new zzdy(this.zzb, this.zzc, v03Var);
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdy) create((q13) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        wjf.b(obj);
        if (i != 0) {
            return obj;
        }
        Application application = this.zzb;
        String str = this.zzc;
        this.zza = 1;
        Object zzd = zzdz.zzd(application, str, this);
        r13 r13Var = r13.a;
        return zzd == r13Var ? r13Var : zzd;
    }
}
