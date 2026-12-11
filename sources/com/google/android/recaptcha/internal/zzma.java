package com.google.android.recaptcha.internal;

import android.content.Context;
import android.webkit.WebView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzma extends hob implements rv4 {
    final /* synthetic */ zzmb zza;
    final /* synthetic */ Context zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzma(zzmb zzmbVar, Context context, dz2 dz2Var) {
        super(2, dz2Var);
        this.zza = zzmbVar;
        this.zzb = context;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        return new zzma(this.zza, this.zzb, dz2Var);
    }

    @Override // rv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzma) create((yz2) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        WebView webView;
        w6f.b(obj);
        zzmb zzmbVar = this.zza;
        webView = zzmbVar.zza;
        if (webView == null) {
            webView = new WebView(this.zzb);
        }
        zzmbVar.zza = webView;
        return webView;
    }
}
