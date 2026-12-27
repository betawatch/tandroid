// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jt8 {
    public final /* synthetic */ hs8 a;

    public jt8(hs8 hs8Var) {
        this.a = hs8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        an.h3(new jr7(this, Integer.parseInt(str), (byte) 10));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        an.h3(new ht8(this, (byte) 0));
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
        hs8 hs8Var = this.a;
        hs8Var.L = i * 1000;
        String str = hs8Var.s;
        if (str != null) {
            hs8Var.g(str);
            hs8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        hs8 hs8Var = this.a;
        boolean z = hs8Var.K;
        boolean z2 = false;
        byte b = 1;
        hs8Var.K = parseInt == 1 || parseInt == 3;
        hs8Var.a(z);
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
        if (i == 3 && hs8Var.h.getVisibility() != 4) {
            an.i3(new ht8(this, b), 300L);
        }
        an.h3(new l47(this, z2, i, b));
    }
}
