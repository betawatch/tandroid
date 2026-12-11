package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final yz2 zzb;

    public zzis(WebView webView, yz2 yz2Var) {
        this.zza = webView;
        this.zzb = yz2Var;
    }

    public final void zzb(String str, String... strArr) {
        q3e.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
