// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qv3 {
    public final /* synthetic */ rv3 a;

    public qv3(rv3 rv3Var) {
        this.a = rv3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            gl.d3(new ih3(this, (byte) 26));
        }
    }
}
