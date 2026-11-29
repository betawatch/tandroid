package com.google.android.recaptcha.internal;

import android.app.Application;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class zzdy extends yib implements kt4 {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdy(Application application, String str, fy2 fy2Var) {
        super(2, fy2Var);
        this.zzb = application;
        this.zzc = str;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        return new zzdy(this.zzb, this.zzc, fy2Var);
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdy) create((az2) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        w0f.b(obj);
        if (i != 0) {
            return obj;
        }
        Application application = this.zzb;
        String str = this.zzc;
        this.zza = 1;
        Object zzd = zzdz.zzd(application, str, this);
        bz2 bz2Var = bz2.a;
        return zzd == bz2Var ? bz2Var : zzd;
    }
}
