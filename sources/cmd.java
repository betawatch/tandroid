// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cmd {
    public final /* synthetic */ dmd a;

    public cmd(dmd dmdVar) {
        this.a = dmdVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        cn.g3(new xjd(this, str, (byte) 7));
    }
}
