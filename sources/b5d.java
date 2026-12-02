// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
