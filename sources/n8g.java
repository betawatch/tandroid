// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n8g {
    public final /* synthetic */ o8g a;

    public n8g(o8g o8gVar) {
        this.a = o8gVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        pm.h3(new d5g(this, str, (byte) 13));
    }
}
