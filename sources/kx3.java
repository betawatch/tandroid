// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
