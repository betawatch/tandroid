package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final l03 zzb;

    public zzis(WebView webView, l03 l03Var) {
        this.zza = webView;
        this.zzb = l03Var;
    }

    public final void zzb(String str, String... strArr) {
        u5e.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
