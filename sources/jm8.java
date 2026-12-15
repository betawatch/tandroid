// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jm8 {
    public final /* synthetic */ gl8 a;

    public jm8(gl8 gl8Var) {
        this.a = gl8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        bm.f3(new ki7(this, Integer.parseInt(str), (byte) 11));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        bm.f3(new hm8(this, (byte) 0));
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
        gl8 gl8Var = this.a;
        gl8Var.I = i * 1000;
        String str = gl8Var.s;
        if (str != null) {
            gl8Var.g(str);
            gl8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        gl8 gl8Var = this.a;
        boolean z = gl8Var.H;
        boolean z2 = false;
        byte b = 1;
        gl8Var.H = parseInt == 1 || parseInt == 3;
        gl8Var.a(z);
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
        if (i == 3 && gl8Var.h.getVisibility() != 4) {
            bm.g3(new hm8(this, b), 300L);
        }
        bm.f3(new by6(this, z2, i, b));
    }
}
