// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class si8 {
    public final /* synthetic */ qh8 a;

    public si8(qh8 qh8Var) {
        this.a = qh8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        ol.d3(new ni7((Object) this, Integer.parseInt(str), (byte) 8));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        ol.d3(new qi8(this, (byte) 0));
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
        qh8 qh8Var = this.a;
        qh8Var.I = i * 1000;
        String str = qh8Var.s;
        if (str != null) {
            qh8Var.g(str);
            qh8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        qh8 qh8Var = this.a;
        boolean z = qh8Var.H;
        boolean z2 = false;
        byte b = 1;
        qh8Var.H = parseInt == 1 || parseInt == 3;
        qh8Var.a(z);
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
        if (i == 3 && qh8Var.h.getVisibility() != 4) {
            ol.e3(new qi8(this, b), 300L);
        }
        ol.d3(new tv6(this, z2, i, b));
    }
}
