// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ox3 {
    public final /* synthetic */ px3 a;

    public ox3(px3 px3Var) {
        this.a = px3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            pm.h3(new qb3(this, (byte) 29));
        }
    }
}
