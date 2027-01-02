// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cg8 {
    public final /* synthetic */ af8 a;

    public cg8(af8 af8Var) {
        this.a = af8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        pm.h3(new ff7((Object) this, Integer.parseInt(str), (byte) 10));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        pm.h3(new ag8(this, (byte) 0));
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
        af8 af8Var = this.a;
        af8Var.L = i * 1000;
        String str = af8Var.s;
        if (str != null) {
            af8Var.f(str);
            af8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        af8 af8Var = this.a;
        boolean z = af8Var.K;
        boolean z2 = false;
        byte b = 1;
        af8Var.K = parseInt == 1 || parseInt == 3;
        af8Var.a(z);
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
        if (i == 3 && af8Var.h.getVisibility() != 4) {
            pm.i3(new ag8(this, b), 300L);
        }
        pm.h3(new gt6(this, z2, i, b));
    }
}
