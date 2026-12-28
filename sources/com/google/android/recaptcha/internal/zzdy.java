package com.google.android.recaptcha.internal;

import android.app.Application;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
final class zzdy extends dob implements kx4 {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdy(Application application, String str, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzb = application;
        this.zzc = str;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new zzdy(this.zzb, this.zzc, uy2Var);
    }

    @Override // kx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdy) create((pz2) obj, (uy2) obj2)).invokeSuspend(j4f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        gwh.b(obj);
        if (i != 0) {
            return obj;
        }
        Application application = this.zzb;
        String str = this.zzc;
        this.zza = 1;
        Object zzd = zzdz.zzd(application, str, this);
        qz2 qz2Var = qz2.a;
        return zzd == qz2Var ? qz2Var : zzd;
    }
}
