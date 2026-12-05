package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zzis {
    private final WebView zza;
    private final rz2 zzb;

    public zzis(WebView webView, rz2 rz2Var) {
        this.zza = webView;
        this.zzb = rz2Var;
    }

    public final void zzb(String str, String... strArr) {
        z2e.b(this.zzb, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null));
    }
}
