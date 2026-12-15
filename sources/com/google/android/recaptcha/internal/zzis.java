package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final l03 zzb;

    public zzis(WebView webView, l03 l03Var) {
        this.zza = webView;
        this.zzb = l03Var;
    }

    public final void zzb(String str, String... strArr) {
        s5e.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
