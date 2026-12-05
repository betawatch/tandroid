package com.google.android.recaptcha.internal;

import android.webkit.WebView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
final class zzli extends hnb implements jv4 {
    Object zza;
    int zzb;
    final /* synthetic */ zzly zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzli(zzly zzlyVar, String str, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzc = zzlyVar;
        this.zzd = str;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzli(this.zzc, this.zzd, wy2Var);
    }

    @Override // jv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzli) create((zzgr) obj, (wy2) obj2)).invokeSuspend(vgc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        String zza;
        try {
            if (this.zzb != 0) {
                zza = (String) this.zza;
                e6f.b(obj);
            } else {
                e6f.b(obj);
                zzly zzlyVar = this.zzc;
                zza = zzly.zzm(zzlyVar).zza();
                this.zza = zza;
                this.zzb = 1;
                obj = zzlyVar.zzv(this);
                sz2 sz2Var = sz2.a;
                if (obj == sz2Var) {
                    return sz2Var;
                }
            }
            ((WebView) obj).loadDataWithBaseURL(zza, this.zzd, "text/html", "utf-8", null);
            return vgc.a;
        } catch (Exception e) {
            zzcg zzcgVar = new zzcg(zzce.zzb, zzcd.zzU, e.getMessage(), null, 8, null);
            ((mr2) this.zzc.zzz()).P(zzcgVar);
            throw zzcgVar;
        }
    }
}
