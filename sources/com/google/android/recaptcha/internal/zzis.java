package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final rz2 zzb;

    public zzis(WebView webView, rz2 rz2Var) {
        this.zza = webView;
        this.zzb = rz2Var;
    }

    public final void zzb(String str, String... strArr) {
        j1e.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
