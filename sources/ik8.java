// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ik8 {
    public final /* synthetic */ fj8 a;

    public ik8(fj8 fj8Var) {
        this.a = fj8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        ul.e3(new ej7(this, Integer.parseInt(str), (byte) 10));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        ul.e3(new gk8(this, (byte) 0));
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
        fj8 fj8Var = this.a;
        fj8Var.I = i * 1000;
        String str = fj8Var.s;
        if (str != null) {
            fj8Var.g(str);
            fj8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        fj8 fj8Var = this.a;
        boolean z = fj8Var.H;
        boolean z2 = false;
        byte b = 1;
        fj8Var.H = parseInt == 1 || parseInt == 3;
        fj8Var.a(z);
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
        if (i == 3 && fj8Var.h.getVisibility() != 4) {
            ul.f3(new gk8(this, b), 300L);
        }
        ul.e3(new kw6(this, z2, i, b));
    }
}
