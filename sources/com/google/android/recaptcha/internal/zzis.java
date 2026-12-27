package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final j23 zzb;

    public zzis(WebView webView, j23 j23Var) {
        this.zza = webView;
        this.zzb = j23Var;
    }

    public final void zzb(String str, String... strArr) {
        z0g.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
