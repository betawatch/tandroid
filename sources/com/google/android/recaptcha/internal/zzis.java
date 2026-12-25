package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final q23 zzb;

    public zzis(WebView webView, q23 q23Var) {
        this.zza = webView;
        this.zzb = q23Var;
    }

    public final void zzb(String str, String... strArr) {
        the.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
