package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final fy2 zzb;

    public zzis(WebView webView, fy2 fy2Var) {
        this.zza = webView;
        this.zzb = fy2Var;
    }

    public final void zzb(String str, String... strArr) {
        czd.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
