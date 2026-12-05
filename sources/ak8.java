// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ak8 {
    public final /* synthetic */ xi8 a;

    public ak8(xi8 xi8Var) {
        this.a = xi8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        pl.e3(new yi7(this, Integer.parseInt(str), (byte) 10));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        pl.e3(new yj8(this, (byte) 0));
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
        xi8 xi8Var = this.a;
        xi8Var.I = i * 1000;
        String str = xi8Var.s;
        if (str != null) {
            xi8Var.g(str);
            xi8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        xi8 xi8Var = this.a;
        boolean z = xi8Var.H;
        boolean z2 = false;
        byte b = 1;
        xi8Var.H = parseInt == 1 || parseInt == 3;
        xi8Var.a(z);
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
        if (i == 3 && xi8Var.h.getVisibility() != 4) {
            pl.f3(new yj8(this, b), 300L);
        }
        pl.e3(new ew6(this, z2, i, b));
    }
}
