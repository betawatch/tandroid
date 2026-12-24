// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nu8 {
    public final /* synthetic */ lt8 a;

    public nu8(lt8 lt8Var) {
        this.a = lt8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        cn.g3(new ds7(this, Integer.parseInt(str), (byte) 10));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        cn.g3(new lu8(this, (byte) 0));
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
        lt8 lt8Var = this.a;
        lt8Var.L = i * 1000;
        String str = lt8Var.s;
        if (str != null) {
            lt8Var.g(str);
            lt8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        int i;
        int parseInt = Integer.parseInt(str);
        lt8 lt8Var = this.a;
        boolean z = lt8Var.K;
        boolean z2 = false;
        byte b = 1;
        lt8Var.K = parseInt == 1 || parseInt == 3;
        lt8Var.a(z);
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
        if (i == 3 && lt8Var.h.getVisibility() != 4) {
            cn.h3(new lu8(this, b), 300L);
        }
        cn.g3(new g57(this, z2, i, b));
    }
}
