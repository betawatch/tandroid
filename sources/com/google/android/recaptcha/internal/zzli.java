package com.google.android.recaptcha.internal;

import android.webkit.WebView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzli extends bzb implements o15 {
    Object zza;
    int zzb;
    final /* synthetic */ zzly zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzli(zzly zzlyVar, String str, v13 v13Var) {
        super(2, v13Var);
        this.zzc = zzlyVar;
        this.zzd = str;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        return new zzli(this.zzc, this.zzd, v13Var);
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzli) create((zzgr) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        String zza;
        try {
            if (this.zzb != 0) {
                zza = (String) this.zza;
                blf.b(obj);
            } else {
                blf.b(obj);
                zzly zzlyVar = this.zzc;
                zza = zzly.zzm(zzlyVar).zza();
                this.zza = zza;
                this.zzb = 1;
                obj = zzlyVar.zzv(this);
                r23 r23Var = r23.a;
                if (obj == r23Var) {
                    return r23Var;
                }
            }
            ((WebView) obj).loadDataWithBaseURL(zza, this.zzd, "text/html", "utf-8", null);
            return etc.a;
        } catch (Exception e) {
            zzcg zzcgVar = new zzcg(zzce.zzb, zzcd.zzU, e.getMessage(), null, 8, null);
            ((mu2) this.zzc.zzz()).P(zzcgVar);
            throw zzcgVar;
        }
    }
}
