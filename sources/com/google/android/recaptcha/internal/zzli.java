package com.google.android.recaptcha.internal;

import android.webkit.WebView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
final class zzli extends ulb implements bv4 {
    Object zza;
    int zzb;
    final /* synthetic */ zzly zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzli(zzly zzlyVar, String str, xy2 xy2Var) {
        super(2, xy2Var);
        this.zzc = zzlyVar;
        this.zzd = str;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        return new zzli(this.zzc, this.zzd, xy2Var);
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzli) create((zzgr) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        String zza;
        try {
            if (this.zzb != 0) {
                zza = (String) this.zza;
                j4f.b(obj);
            } else {
                j4f.b(obj);
                zzly zzlyVar = this.zzc;
                zza = zzly.zzm(zzlyVar).zza();
                this.zza = zza;
                this.zzb = 1;
                obj = zzlyVar.zzv(this);
                tz2 tz2Var = tz2.a;
                if (obj == tz2Var) {
                    return tz2Var;
                }
            }
            ((WebView) obj).loadDataWithBaseURL(zza, this.zzd, "text/html", "utf-8", null);
            return gfc.a;
        } catch (Exception e) {
            zzcg zzcgVar = new zzcg(zzce.zzb, zzcd.zzU, e.getMessage(), null, 8, null);
            ((mr2) this.zzc.zzz()).P(zzcgVar);
            throw zzcgVar;
        }
    }
}
