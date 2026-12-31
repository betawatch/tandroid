package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzir extends ajb implements vu4 {
    final /* synthetic */ String[] zza;
    final /* synthetic */ zzis zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzir(String[] strArr, zzis zzisVar, String str, hx2 hx2Var) {
        super(2, hx2Var);
        this.zza = strArr;
        this.zzb = zzisVar;
        this.zzc = str;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        return new zzir(this.zza, this.zzb, this.zzc, hx2Var);
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzir) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        WebView webView;
        x7i.b(obj);
        String[] strArr = this.zza;
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add("\"" + str + "\"");
        }
        zzis zzisVar = this.zzb;
        String str2 = this.zzc;
        webView = zzisVar.zza;
        webView.evaluateJavascript(str2 + "(" + zl2.f(arrayList, ",", null, null, null, 62) + ")", null);
        return fgf.a;
    }
}
