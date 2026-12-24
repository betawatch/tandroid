// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class m24 {
    public final /* synthetic */ n24 a;

    public m24(n24 n24Var) {
        this.a = n24Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            cn.g3(new j24((Object) this, (byte) 1));
        }
    }
}
