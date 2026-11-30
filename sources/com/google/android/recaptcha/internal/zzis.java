package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final dy2 zzb;

    public zzis(WebView webView, dy2 dy2Var) {
        this.zza = webView;
        this.zzb = dy2Var;
    }

    public final void zzb(String str, String... strArr) {
        cxd.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
