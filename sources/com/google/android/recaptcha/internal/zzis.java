package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final s23 zzb;

    public zzis(WebView webView, s23 s23Var) {
        this.zza = webView;
        this.zzb = s23Var;
    }

    public final void zzb(String str, String... strArr) {
        bje.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
