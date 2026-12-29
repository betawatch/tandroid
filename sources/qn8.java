// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qn8 {
    public final /* synthetic */ pm8 a;

    public qn8(pm8 pm8Var) {
        this.a = pm8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        nm.h3(new yl7(this, Integer.parseInt(str), (byte) 10));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        nm.h3(new on8(this, (byte) 0));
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
        pm8 pm8Var = this.a;
        pm8Var.L = i * 1000;
        String str = pm8Var.s;
        if (str != null) {
            pm8Var.f(str);
            pm8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        pm8 pm8Var = this.a;
        boolean z = pm8Var.K;
        boolean z2 = false;
        byte b = 1;
        pm8Var.K = parseInt == 1 || parseInt == 3;
        pm8Var.a(z);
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
        if (i == 3 && pm8Var.h.getVisibility() != 4) {
            nm.i3(new on8(this, b), 300L);
        }
        nm.h3(new lz6(this, z2, i, b));
    }
}
