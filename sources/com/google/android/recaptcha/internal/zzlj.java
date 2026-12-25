package com.google.android.recaptcha.internal;

import android.webkit.WebView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzlj extends bzb implements o15 {
    int zza;
    final /* synthetic */ zzly zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlj(zzly zzlyVar, String str, v13 v13Var) {
        super(2, v13Var);
        this.zzb = zzlyVar;
        this.zzc = str;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        return new zzlj(this.zzb, this.zzc, v13Var);
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlj) create((q23) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        blf.b(obj);
        if (i == 0) {
            zzly zzlyVar = this.zzb;
            this.zza = 1;
            obj = zzlyVar.zzv(this);
            r23 r23Var = r23.a;
            if (obj == r23Var) {
                return r23Var;
            }
        }
        ((WebView) obj).evaluateJavascript("recaptcha.m.Main.execute(\"" + this.zzc + "\")", null);
        return etc.a;
    }
}
