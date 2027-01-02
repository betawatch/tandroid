package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final cx2 zzb;

    public zzis(WebView webView, cx2 cx2Var) {
        this.zza = webView;
        this.zzb = cx2Var;
    }

    public final void zzb(String str, String... strArr) {
        v4h.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
