// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sx3 {
    public final /* synthetic */ tx3 a;

    public sx3(tx3 tx3Var) {
        this.a = tx3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            am.f3(new kf3(this, (byte) 28));
        }
    }
}
