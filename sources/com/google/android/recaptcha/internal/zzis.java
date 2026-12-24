package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final i03 zzb;

    public zzis(WebView webView, i03 i03Var) {
        this.zza = webView;
        this.zzb = i03Var;
    }

    public final void zzb(String str, String... strArr) {
        y8e.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
