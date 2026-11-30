// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pf8 {
    public final /* synthetic */ ne8 a;

    public pf8(ne8 ne8Var) {
        this.a = ne8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        gl.d3(new vf7((Object) this, Integer.parseInt(str), (byte) 8));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        gl.d3(new nf8(this, (byte) 0));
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
        ne8 ne8Var = this.a;
        ne8Var.I = i * 1000;
        String str = ne8Var.s;
        if (str != null) {
            ne8Var.g(str);
            ne8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        ne8 ne8Var = this.a;
        boolean z = ne8Var.H;
        boolean z2 = false;
        byte b = 1;
        ne8Var.H = parseInt == 1 || parseInt == 3;
        ne8Var.a(z);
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
        if (i == 3 && ne8Var.h.getVisibility() != 4) {
            gl.e3(new nf8(this, b), 300L);
        }
        gl.d3(new at6(this, z2, i, b));
    }
}
