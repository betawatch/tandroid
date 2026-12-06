package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final wz2 zzb;

    public zzis(WebView webView, wz2 wz2Var) {
        this.zza = webView;
        this.zzb = wz2Var;
    }

    public final void zzb(String str, String... strArr) {
        e3e.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
