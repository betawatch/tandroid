// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kad {
    public final /* synthetic */ lad a;

    public kad(lad ladVar) {
        this.a = ladVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        bm.f3(new r8d(this, str, (byte) 6));
    }
}
