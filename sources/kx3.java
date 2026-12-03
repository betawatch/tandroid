// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
