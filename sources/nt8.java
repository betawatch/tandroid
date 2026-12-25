// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class nt8 {
    public final /* synthetic */ ls8 a;

    public nt8(ls8 ls8Var) {
        this.a = ls8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        cn.g3(new pr7(this, Integer.parseInt(str), (byte) 10));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        cn.g3(new lt8(this, (byte) 0));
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
        ls8 ls8Var = this.a;
        ls8Var.L = i * 1000;
        String str = ls8Var.s;
        if (str != null) {
            ls8Var.g(str);
            ls8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        ls8 ls8Var = this.a;
        boolean z = ls8Var.K;
        boolean z2 = false;
        byte b = 1;
        ls8Var.K = parseInt == 1 || parseInt == 3;
        ls8Var.a(z);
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
        if (i == 3 && ls8Var.h.getVisibility() != 4) {
            cn.h3(new lt8(this, b), 300L);
        }
        cn.g3(new s47(this, z2, i, b));
    }
}
