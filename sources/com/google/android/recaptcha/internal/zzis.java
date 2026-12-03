package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final sz2 zzb;

    public zzis(WebView webView, sz2 sz2Var) {
        this.zza = webView;
        this.zzb = sz2Var;
    }

    public final void zzb(String str, String... strArr) {
        j1e.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
