// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class lx3 {
    public final /* synthetic */ mx3 a;

    public lx3(mx3 mx3Var) {
        this.a = mx3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            pl.e3(new cf3(this, (byte) 28));
        }
    }
}
