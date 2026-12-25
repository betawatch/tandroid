// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k24 {
    public final /* synthetic */ l24 a;

    public k24(l24 l24Var) {
        this.a = l24Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            cn.g3(new b24(this, (byte) 2));
        }
    }
}
