// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gy3 {
    public final /* synthetic */ hy3 a;

    public gy3(hy3 hy3Var) {
        this.a = hy3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            bm.f3(new xf3(this, (byte) 28));
        }
    }
}
