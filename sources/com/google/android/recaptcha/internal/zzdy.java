package com.google.android.recaptcha.internal;

import android.app.Application;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class zzdy extends lqb implements lx4 {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdy(Application application, String str, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = application;
        this.zzc = str;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzdy(this.zzb, this.zzc, wy2Var);
    }

    @Override // lx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdy) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        wzh.b(obj);
        if (i != 0) {
            return obj;
        }
        Application application = this.zzb;
        String str = this.zzc;
        this.zza = 1;
        Object zzd = zzdz.zzd(application, str, this);
        sz2 sz2Var = sz2.a;
        return zzd == sz2Var ? sz2Var : zzd;
    }
}
