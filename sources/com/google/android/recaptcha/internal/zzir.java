package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzir extends hob implements rv4 {
    final /* synthetic */ String[] zza;
    final /* synthetic */ zzis zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzir(String[] strArr, zzis zzisVar, String str, dz2 dz2Var) {
        super(2, dz2Var);
        this.zza = strArr;
        this.zzb = zzisVar;
        this.zzc = str;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        return new zzir(this.zza, this.zzb, this.zzc, dz2Var);
    }

    @Override // rv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzir) create((yz2) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        WebView webView;
        w6f.b(obj);
        String[] strArr = this.zza;
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add("\"" + str + "\"");
        }
        zzis zzisVar = this.zzb;
        String str2 = this.zzc;
        webView = zzisVar.zza;
        webView.evaluateJavascript(str2 + "(" + sn2.f(arrayList, ",", null, null, null, 62) + ")", null);
        return mhc.a;
    }
}
