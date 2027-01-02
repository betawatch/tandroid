// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h8g {
    public final /* synthetic */ i8g a;

    public h8g(i8g i8gVar) {
        this.a = i8gVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        pm.h3(new i2g(this, str, (byte) 15));
    }
}
