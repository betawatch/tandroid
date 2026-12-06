// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qx3 {
    public final /* synthetic */ rx3 a;

    public qx3(rx3 rx3Var) {
        this.a = rx3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            ul.e3(new hf3(this, (byte) 28));
        }
    }
}
