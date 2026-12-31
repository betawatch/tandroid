package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final cy2 zzb;

    public zzis(WebView webView, cy2 cy2Var) {
        this.zza = webView;
        this.zzb = cy2Var;
    }

    public final void zzb(String str, String... strArr) {
        w4h.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
