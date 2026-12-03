package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
final class zzir extends ulb implements bv4 {
    final /* synthetic */ String[] zza;
    final /* synthetic */ zzis zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzir(String[] strArr, zzis zzisVar, String str, xy2 xy2Var) {
        super(2, xy2Var);
        this.zza = strArr;
        this.zzb = zzisVar;
        this.zzc = str;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        return new zzir(this.zza, this.zzb, this.zzc, xy2Var);
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzir) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        WebView webView;
        j4f.b(obj);
        String[] strArr = this.zza;
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add("\"" + str + "\"");
        }
        zzis zzisVar = this.zzb;
        String str2 = this.zzc;
        webView = zzisVar.zza;
        webView.evaluateJavascript(str2 + "(" + kn2.f(arrayList, ",", null, null, null, 62) + ")", null);
        return gfc.a;
    }
}
