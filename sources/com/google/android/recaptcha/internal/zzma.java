package com.google.android.recaptcha.internal;

import android.content.Context;
import android.webkit.WebView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
final class zzma extends dob implements kx4 {
    final /* synthetic */ zzmb zza;
    final /* synthetic */ Context zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzma(zzmb zzmbVar, Context context, uy2 uy2Var) {
        super(2, uy2Var);
        this.zza = zzmbVar;
        this.zzb = context;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new zzma(this.zza, this.zzb, uy2Var);
    }

    @Override // kx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzma) create((pz2) obj, (uy2) obj2)).invokeSuspend(j4f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        WebView webView;
        gwh.b(obj);
        zzmb zzmbVar = this.zza;
        webView = zzmbVar.zza;
        if (webView == null) {
            webView = new WebView(this.zzb);
        }
        zzmbVar.zza = webView;
        return webView;
    }
}
