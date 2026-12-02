package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
