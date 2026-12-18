// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class at8 {
    public final /* synthetic */ yr8 a;

    public at8(yr8 yr8Var) {
        this.a = yr8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        cm.f3(new do7(this, Integer.parseInt(str), (byte) 11));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        cm.f3(new ys8(this, (byte) 0));
    }

    @JavascriptInterface
    public void onPlayerNotifyBufferedPosition(float f) {
        this.a.N = f;
    }

    @JavascriptInterface
    public void onPlayerNotifyCurrentPosition(int i) {
        this.a.M = i * 1000;
    }

    @JavascriptInterface
    public void onPlayerNotifyDuration(int i) {
        yr8 yr8Var = this.a;
        yr8Var.L = i * 1000;
        String str = yr8Var.s;
        if (str != null) {
            yr8Var.g(str);
            yr8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        yr8 yr8Var = this.a;
        boolean z = yr8Var.K;
        boolean z2 = false;
        byte b = 1;
        yr8Var.K = parseInt == 1 || parseInt == 3;
        yr8Var.a(z);
        if (parseInt != 0) {
            if (parseInt != 1) {
                i = 2;
                if (parseInt == 2) {
                    i = 3;
                } else if (parseInt != 3) {
                    i = 1;
                }
            } else {
                i = 3;
            }
            z2 = true;
        } else {
            i = 4;
        }
        if (i == 3 && yr8Var.h.getVisibility() != 4) {
            cm.g3(new ys8(this, b), 300L);
        }
        cm.f3(new x37(this, z2, i, b));
    }
}
