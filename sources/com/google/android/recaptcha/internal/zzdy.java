package com.google.android.recaptcha.internal;

import android.app.Application;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzdy extends i0c implements q15 {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdy(Application application, String str, x13 x13Var) {
        super(2, x13Var);
        this.zzb = application;
        this.zzc = str;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        return new zzdy(this.zzb, this.zzc, x13Var);
    }

    @Override // q15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdy) create((s23) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        jmf.b(obj);
        if (i != 0) {
            return obj;
        }
        Application application = this.zzb;
        String str = this.zzc;
        this.zza = 1;
        Object zzd = zzdz.zzd(application, str, this);
        t23 t23Var = t23.a;
        return zzd == t23Var ? t23Var : zzd;
    }
}
