// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tv3 {
    public final /* synthetic */ uv3 a;

    public tv3(uv3 uv3Var) {
        this.a = uv3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            hl.d3(new lh3(this, (byte) 26));
        }
    }
}
