package com.google.android.recaptcha.internal;

import android.app.Application;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
final class zzdx extends hnb implements jv4 {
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

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzdx(this.zzb, this.zzc, this.zzd, wy2Var);
    }

    @Override // jv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdx) create((rz2) obj, (wy2) obj2)).invokeSuspend(vgc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        e6f.b(obj);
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
