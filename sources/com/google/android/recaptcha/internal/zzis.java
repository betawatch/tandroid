package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final yy2 zzb;

    public zzis(WebView webView, yy2 yy2Var) {
        this.zza = webView;
        this.zzb = yy2Var;
    }

    public final void zzb(String str, String... strArr) {
        k0e.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
