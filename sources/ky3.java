// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ky3 {
    public final /* synthetic */ ly3 a;

    public ky3(ly3 ly3Var) {
        this.a = ly3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            bm.g3(new uf3(this, (byte) 26));
        }
    }
}
