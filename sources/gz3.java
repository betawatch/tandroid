// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gz3 {
    public final /* synthetic */ hz3 a;

    public gz3(hz3 hz3Var) {
        this.a = hz3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            nm.h3(new xy3(this, (byte) 2));
        }
    }
}
