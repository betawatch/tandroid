// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ol8 {
    public final /* synthetic */ lk8 a;

    public ol8(lk8 lk8Var) {
        this.a = lk8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        bm.f3(new xh7(this, Integer.parseInt(str), (byte) 11));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        bm.f3(new ml8(this, (byte) 0));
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
        lk8 lk8Var = this.a;
        lk8Var.I = i * 1000;
        String str = lk8Var.s;
        if (str != null) {
            lk8Var.g(str);
            lk8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        lk8 lk8Var = this.a;
        boolean z = lk8Var.H;
        boolean z2 = false;
        byte b = 1;
        lk8Var.H = parseInt == 1 || parseInt == 3;
        lk8Var.a(z);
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
        if (i == 3 && lk8Var.h.getVisibility() != 4) {
            bm.g3(new ml8(this, b), 300L);
        }
        bm.f3(new px6(this, z2, i, b));
    }
}
