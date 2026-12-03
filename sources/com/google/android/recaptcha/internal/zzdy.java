package com.google.android.recaptcha.internal;

import android.app.Application;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
final class zzdy extends ulb implements bv4 {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdy(Application application, String str, xy2 xy2Var) {
        super(2, xy2Var);
        this.zzb = application;
        this.zzc = str;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        return new zzdy(this.zzb, this.zzc, xy2Var);
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdy) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        j4f.b(obj);
        if (i != 0) {
            return obj;
        }
        Application application = this.zzb;
        String str = this.zzc;
        this.zza = 1;
        Object zzd = zzdz.zzd(application, str, this);
        tz2 tz2Var = tz2.a;
        return zzd == tz2Var ? tz2Var : zzd;
    }
}
