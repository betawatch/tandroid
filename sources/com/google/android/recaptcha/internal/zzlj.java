package com.google.android.recaptcha.internal;

import android.webkit.WebView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzlj extends gyb implements l05 {
    int zza;
    final /* synthetic */ zzly zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlj(zzly zzlyVar, String str, v03 v03Var) {
        super(2, v03Var);
        this.zzb = zzlyVar;
        this.zzc = str;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        return new zzlj(this.zzb, this.zzc, v03Var);
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlj) create((q13) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        wjf.b(obj);
        if (i == 0) {
            zzly zzlyVar = this.zzb;
            this.zza = 1;
            obj = zzlyVar.zzv(this);
            r13 r13Var = r13.a;
            if (obj == r13Var) {
                return r13Var;
            }
        }
        ((WebView) obj).evaluateJavascript("recaptcha.m.Main.execute(\"" + this.zzc + "\")", null);
        return fsc.a;
    }
}
