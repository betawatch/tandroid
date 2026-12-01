// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bi8 {
    public final /* synthetic */ zg8 a;

    public bi8(zg8 zg8Var) {
        this.a = zg8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        gl.d3(new zh7((Object) this, Integer.parseInt(str), (byte) 7));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        gl.d3(new zh8(this, (byte) 0));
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
        zg8 zg8Var = this.a;
        zg8Var.I = i * 1000;
        String str = zg8Var.s;
        if (str != null) {
            zg8Var.g(str);
            zg8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        zg8 zg8Var = this.a;
        boolean z = zg8Var.H;
        boolean z2 = false;
        byte b = 1;
        zg8Var.H = parseInt == 1 || parseInt == 3;
        zg8Var.a(z);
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
        if (i == 3 && zg8Var.h.getVisibility() != 4) {
            gl.e3(new zh8(this, b), 300L);
        }
        gl.d3(new av6(this, z2, i, b));
    }
}
