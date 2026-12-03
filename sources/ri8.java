// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ri8 {
    public final /* synthetic */ ph8 a;

    public ri8(ph8 ph8Var) {
        this.a = ph8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        ol.d3(new mi7((Object) this, Integer.parseInt(str), (byte) 8));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        ol.d3(new pi8(this, (byte) 0));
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
        ph8 ph8Var = this.a;
        ph8Var.I = i * 1000;
        String str = ph8Var.s;
        if (str != null) {
            ph8Var.g(str);
            ph8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        ph8 ph8Var = this.a;
        boolean z = ph8Var.H;
        boolean z2 = false;
        byte b = 1;
        ph8Var.H = parseInt == 1 || parseInt == 3;
        ph8Var.a(z);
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
        if (i == 3 && ph8Var.h.getVisibility() != 4) {
            ol.e3(new pi8(this, b), 300L);
        }
        ol.d3(new sv6(this, z2, i, b));
    }
}
