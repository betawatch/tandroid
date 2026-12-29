package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final rz2 zzb;

    public zzis(WebView webView, rz2 rz2Var) {
        this.zza = webView;
        this.zzb = rz2Var;
    }

    public final void zzb(String str, String... strArr) {
        uwg.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
