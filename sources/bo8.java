// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class bo8 {
    public final /* synthetic */ ym8 a;

    public bo8(ym8 ym8Var) {
        this.a = ym8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        bm.g3(new cm7(this, Integer.parseInt(str), (byte) 10));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        bm.g3(new zn8(this, (byte) 0));
    }

    @JavascriptInterface
    public void onPlayerNotifyBufferedPosition(float f) {
        this.a.K = f;
    }

    @JavascriptInterface
    public void onPlayerNotifyCurrentPosition(int i) {
        this.a.J = i * 1000;
    }

    @JavascriptInterface
    public void onPlayerNotifyDuration(int i) {
        ym8 ym8Var = this.a;
        ym8Var.I = i * 1000;
        String str = ym8Var.s;
        if (str != null) {
            ym8Var.g(str);
            ym8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        ym8 ym8Var = this.a;
        boolean z = ym8Var.H;
        boolean z2 = false;
        byte b = 1;
        ym8Var.H = parseInt == 1 || parseInt == 3;
        ym8Var.a(z);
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
        if (i == 3 && ym8Var.h.getVisibility() != 4) {
            bm.h3(new zn8(this, b), 300L);
        }
        bm.g3(new dz6(this, z2, i, b));
    }
}
