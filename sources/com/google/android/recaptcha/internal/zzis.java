package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final k23 zzb;

    public zzis(WebView webView, k23 k23Var) {
        this.zza = webView;
        this.zzb = k23Var;
    }

    public final void zzb(String str, String... strArr) {
        i2g.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
