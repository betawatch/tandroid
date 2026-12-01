package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final yy2 zzb;

    public zzis(WebView webView, yy2 yy2Var) {
        this.zza = webView;
        this.zzb = yy2Var;
    }

    public final void zzb(String str, String... strArr) {
        j0e.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
