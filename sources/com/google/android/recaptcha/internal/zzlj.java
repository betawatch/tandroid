package com.google.android.recaptcha.internal;

import android.webkit.WebView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class zzlj extends lqb implements lx4 {
    int zza;
    final /* synthetic */ zzly zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlj(zzly zzlyVar, String str, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzlyVar;
        this.zzc = str;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzlj(this.zzb, this.zzc, wy2Var);
    }

    @Override // lx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlj) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        wzh.b(obj);
        if (i == 0) {
            zzly zzlyVar = this.zzb;
            this.zza = 1;
            obj = zzlyVar.zzv(this);
            sz2 sz2Var = sz2.a;
            if (obj == sz2Var) {
                return sz2Var;
            }
        }
        ((WebView) obj).evaluateJavascript("recaptcha.m.Main.execute(\"" + this.zzc + "\")", null);
        return a8f.a;
    }
}
