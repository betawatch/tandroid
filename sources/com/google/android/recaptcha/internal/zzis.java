package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final yy2 zzb;

    public zzis(WebView webView, yy2 yy2Var) {
        this.zza = webView;
        this.zzb = yy2Var;
    }

    public final void zzb(String str, String... strArr) {
        k0e.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
