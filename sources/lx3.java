// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class lx3 {
    public final /* synthetic */ mx3 a;

    public lx3(mx3 mx3Var) {
        this.a = mx3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            pl.e3(new cf3(this, (byte) 28));
        }
    }
}
