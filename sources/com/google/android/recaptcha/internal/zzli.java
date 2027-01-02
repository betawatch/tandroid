package com.google.android.recaptcha.internal;

import android.webkit.WebView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class zzli extends sdb implements bt4 {
    Object zza;
    int zzb;
    final /* synthetic */ zzly zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzli(zzly zzlyVar, String str, iw2 iw2Var) {
        super(2, iw2Var);
        this.zzc = zzlyVar;
        this.zzd = str;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        return new zzli(this.zzc, this.zzd, iw2Var);
    }

    @Override // bt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzli) create((zzgr) obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        String zza;
        try {
            if (this.zzb != 0) {
                zza = (String) this.zza;
                d8i.b(obj);
            } else {
                d8i.b(obj);
                zzly zzlyVar = this.zzc;
                zza = zzly.zzm(zzlyVar).zza();
                this.zza = zza;
                this.zzb = 1;
                obj = zzlyVar.zzv(this);
                dx2 dx2Var = dx2.a;
                if (obj == dx2Var) {
                    return dx2Var;
                }
            }
            ((WebView) obj).loadDataWithBaseURL(zza, this.zzd, "text/html", "utf-8", null);
            return egf.a;
        } catch (Exception e) {
            zzcg zzcgVar = new zzcg(zzce.zzb, zzcd.zzU, e.getMessage(), null, 8, null);
            ((gp2) this.zzc.zzz()).P(zzcgVar);
            throw zzcgVar;
        }
    }
}
