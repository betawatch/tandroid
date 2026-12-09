package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final b03 zzb;

    public zzis(WebView webView, b03 b03Var) {
        this.zza = webView;
        this.zzb = b03Var;
    }

    public final void zzb(String str, String... strArr) {
        x3e.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
