// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g24 {
    public final /* synthetic */ h24 a;

    public g24(h24 h24Var) {
        this.a = h24Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            an.h3(new f24((Object) this, (byte) 0));
        }
    }
}
