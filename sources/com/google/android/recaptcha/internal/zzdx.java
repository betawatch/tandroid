package com.google.android.recaptcha.internal;

import android.app.Application;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
final class zzdx extends ulb implements bv4 {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdx(Application application, String str, long j, xy2 xy2Var) {
        super(2, xy2Var);
        this.zzb = application;
        this.zzc = str;
        this.zzd = j;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        return new zzdx(this.zzb, this.zzc, this.zzd, xy2Var);
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdx) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfc.a);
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
        long j = this.zzd;
        this.zza = 1;
        Object zzb = zzdz.zzb(application, str, j, this);
        tz2 tz2Var = tz2.a;
        return zzb == tz2Var ? tz2Var : zzb;
    }
}
