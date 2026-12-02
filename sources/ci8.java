// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ci8 {
    public final /* synthetic */ ah8 a;

    public ci8(ah8 ah8Var) {
        this.a = ah8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        gl.d3(new xh7((Object) this, Integer.parseInt(str), (byte) 7));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        gl.d3(new ai8(this, (byte) 0));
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
        ah8 ah8Var = this.a;
        ah8Var.I = i * 1000;
        String str = ah8Var.s;
        if (str != null) {
            ah8Var.g(str);
            ah8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        ah8 ah8Var = this.a;
        boolean z = ah8Var.H;
        boolean z2 = false;
        byte b = 1;
        ah8Var.H = parseInt == 1 || parseInt == 3;
        ah8Var.a(z);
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
        if (i == 3 && ah8Var.h.getVisibility() != 4) {
            gl.e3(new ai8(this, b), 300L);
        }
        gl.d3(new zu6(this, z2, i, b));
    }
}
