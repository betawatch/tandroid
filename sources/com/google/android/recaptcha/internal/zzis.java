package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final l03 zzb;

    public zzis(WebView webView, l03 l03Var) {
        this.zza = webView;
        this.zzb = l03Var;
    }

    public final void zzb(String str, String... strArr) {
        w5e.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
