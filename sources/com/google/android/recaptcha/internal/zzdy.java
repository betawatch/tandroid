package com.google.android.recaptcha.internal;

import android.app.Application;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
final class zzdy extends hnb implements jv4 {
    int zza;
    final /* synthetic */ Application zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdy(Application application, String str, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = application;
        this.zzc = str;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzdy(this.zzb, this.zzc, wy2Var);
    }

    @Override // jv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdy) create((rz2) obj, (wy2) obj2)).invokeSuspend(vgc.a);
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
        this.zza = 1;
        Object zzd = zzdz.zzd(application, str, this);
        sz2 sz2Var = sz2.a;
        return zzd == sz2Var ? sz2Var : zzd;
    }
}
