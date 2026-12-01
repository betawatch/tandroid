// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class b5d {
    public final /* synthetic */ c5d a;

    public b5d(c5d c5dVar) {
        this.a = c5dVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        gl.d3(new vyc(this, str, (byte) 15));
    }
}
