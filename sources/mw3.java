// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mw3 {
    public final /* synthetic */ nw3 a;

    public mw3(nw3 nw3Var) {
        this.a = nw3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            hm.c3(new ke3(this, (byte) 28));
        }
    }
}
