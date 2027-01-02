// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dw3 {
    public final /* synthetic */ ew3 a;

    public dw3(ew3 ew3Var) {
        this.a = ew3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            pm.h3(new la3(this, (byte) 29));
        }
    }
}
