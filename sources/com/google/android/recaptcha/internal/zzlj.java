package com.google.android.recaptcha.internal;

import android.webkit.WebView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzlj extends hob implements rv4 {
    int zza;
    final /* synthetic */ zzly zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlj(zzly zzlyVar, String str, dz2 dz2Var) {
        super(2, dz2Var);
        this.zzb = zzlyVar;
        this.zzc = str;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        return new zzlj(this.zzb, this.zzc, dz2Var);
    }

    @Override // rv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlj) create((yz2) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        w6f.b(obj);
        if (i == 0) {
            zzly zzlyVar = this.zzb;
            this.zza = 1;
            obj = zzlyVar.zzv(this);
            zz2 zz2Var = zz2.a;
            if (obj == zz2Var) {
                return zz2Var;
            }
        }
        ((WebView) obj).evaluateJavascript("recaptcha.m.Main.execute(\"" + this.zzc + "\")", null);
        return mhc.a;
    }
}
