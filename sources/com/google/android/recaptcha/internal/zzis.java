package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final rz2 zzb;

    public zzis(WebView webView, rz2 rz2Var) {
        this.zza = webView;
        this.zzb = rz2Var;
    }

    public final void zzb(String str, String... strArr) {
        k1e.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
