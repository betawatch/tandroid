package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
final class zzir extends dob implements kx4 {
    final /* synthetic */ String[] zza;
    final /* synthetic */ zzis zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzir(String[] strArr, zzis zzisVar, String str, uy2 uy2Var) {
        super(2, uy2Var);
        this.zza = strArr;
        this.zzb = zzisVar;
        this.zzc = str;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new zzir(this.zza, this.zzb, this.zzc, uy2Var);
    }

    @Override // kx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzir) create((pz2) obj, (uy2) obj2)).invokeSuspend(j4f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        WebView webView;
        gwh.b(obj);
        String[] strArr = this.zza;
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add("\"" + str + "\"");
        }
        zzis zzisVar = this.zzb;
        String str2 = this.zzc;
        webView = zzisVar.zza;
        webView.evaluateJavascript(str2 + "(" + mn2.f(arrayList, ",", null, null, null, 62) + ")", null);
        return j4f.a;
    }
}
