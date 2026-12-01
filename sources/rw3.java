// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rw3 {
    public final /* synthetic */ sw3 a;

    public rw3(sw3 sw3Var) {
        this.a = sw3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            gl.d3(new ie3(this, (byte) 27));
        }
    }
}
