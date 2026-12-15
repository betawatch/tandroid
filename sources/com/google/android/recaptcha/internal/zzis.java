package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final l03 zzb;

    public zzis(WebView webView, l03 l03Var) {
        this.zza = webView;
        this.zzb = l03Var;
    }

    public final void zzb(String str, String... strArr) {
        i5e.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
