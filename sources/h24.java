// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h24 {
    public final /* synthetic */ i24 a;

    public h24(i24 i24Var) {
        this.a = i24Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            an.h3(new g24((Object) this, (byte) 0));
        }
    }
}
