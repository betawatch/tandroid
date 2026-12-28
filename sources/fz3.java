// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fz3 {
    public final /* synthetic */ gz3 a;

    public fz3(gz3 gz3Var) {
        this.a = gz3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            nm.h3(new wy3(this, (byte) 2));
        }
    }
}
