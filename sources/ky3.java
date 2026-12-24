// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ky3 {
    public final /* synthetic */ ly3 a;

    public ky3(ly3 ly3Var) {
        this.a = ly3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            bm.g3(new uf3(this, (byte) 26));
        }
    }
}
