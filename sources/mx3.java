// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mx3 {
    public final /* synthetic */ nx3 a;

    public mx3(nx3 nx3Var) {
        this.a = nx3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            pl.e3(new bf3(this, (byte) 28));
        }
    }
}
