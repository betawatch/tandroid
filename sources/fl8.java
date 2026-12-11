// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fl8 {
    public final /* synthetic */ ck8 a;

    public fl8(ck8 ck8Var) {
        this.a = ck8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        am.f3(new jh7(this, Integer.parseInt(str), (byte) 11));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        am.f3(new dl8(this, (byte) 0));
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
        ck8 ck8Var = this.a;
        ck8Var.I = i * 1000;
        String str = ck8Var.s;
        if (str != null) {
            ck8Var.g(str);
            ck8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        ck8 ck8Var = this.a;
        boolean z = ck8Var.H;
        boolean z2 = false;
        byte b = 1;
        ck8Var.H = parseInt == 1 || parseInt == 3;
        ck8Var.a(z);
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
        if (i == 3 && ck8Var.h.getVisibility() != 4) {
            am.g3(new dl8(this, b), 300L);
        }
        am.f3(new cx6(this, z2, i, b));
    }
}
