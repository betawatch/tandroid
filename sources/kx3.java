// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kx3 {
    public final /* synthetic */ lx3 a;

    public kx3(lx3 lx3Var) {
        this.a = lx3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            ol.d3(new bf3(this, (byte) 28));
        }
    }
}
