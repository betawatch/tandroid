package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final q13 zzb;

    public zzis(WebView webView, q13 q13Var) {
        this.zza = webView;
        this.zzb = q13Var;
    }

    public final void zzb(String str, String... strArr) {
        lge.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
