// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ju8 {
    public final /* synthetic */ ht8 a;

    public ju8(ht8 ht8Var) {
        this.a = ht8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        an.h3(new xr7(this, Integer.parseInt(str), (byte) 10));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        an.h3(new hu8(this, (byte) 0));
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
        ht8 ht8Var = this.a;
        ht8Var.L = i * 1000;
        String str = ht8Var.s;
        if (str != null) {
            ht8Var.g(str);
            ht8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        ht8 ht8Var = this.a;
        boolean z = ht8Var.K;
        boolean z2 = false;
        byte b = 1;
        ht8Var.K = parseInt == 1 || parseInt == 3;
        ht8Var.a(z);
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
        if (i == 3 && ht8Var.h.getVisibility() != 4) {
            an.i3(new hu8(this, b), 300L);
        }
        an.h3(new z47(this, z2, i, b));
    }
}
