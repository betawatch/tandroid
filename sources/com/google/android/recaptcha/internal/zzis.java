package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final pz2 zzb;

    public zzis(WebView webView, pz2 pz2Var) {
        this.zza = webView;
        this.zzb = pz2Var;
    }

    public final void zzb(String str, String... strArr) {
        atg.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
