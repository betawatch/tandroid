// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class im8 {
    public final /* synthetic */ fl8 a;

    public im8(fl8 fl8Var) {
        this.a = fl8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        bm.f3(new ji7(this, Integer.parseInt(str), (byte) 11));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        bm.f3(new gm8(this, (byte) 0));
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
        fl8 fl8Var = this.a;
        fl8Var.I = i * 1000;
        String str = fl8Var.s;
        if (str != null) {
            fl8Var.g(str);
            fl8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        fl8 fl8Var = this.a;
        boolean z = fl8Var.H;
        boolean z2 = false;
        byte b = 1;
        fl8Var.H = parseInt == 1 || parseInt == 3;
        fl8Var.a(z);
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
        if (i == 3 && fl8Var.h.getVisibility() != 4) {
            bm.g3(new gm8(this, b), 300L);
        }
        bm.f3(new ay6(this, z2, i, b));
    }
}
