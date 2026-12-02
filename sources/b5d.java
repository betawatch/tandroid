// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
