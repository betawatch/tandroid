package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final az2 zzb;

    public zzis(WebView webView, az2 az2Var) {
        this.zza = webView;
        this.zzb = az2Var;
    }

    public final void zzb(String str, String... strArr) {
        vxd.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
