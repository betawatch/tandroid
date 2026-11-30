// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.IOException;
import java.io.RandomAccessFile;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class o59 extends p59 {
    public volatile RLottieNative V0;
    public boolean W0;
    public boolean X0;
    public volatile boolean Y0;
    public boolean Z0;
    public final int a1;
    public int b1;

    public o59(String str, int i, int i2) {
        super(i, i2);
        String w2;
        this.a1 = -1;
        this.K = (byte) 1;
        if ("🎲".equals(str)) {
            w2 = hl.w2(null, R.raw.diceloop);
            this.a1 = 60;
        } else {
            w2 = "🎯".equals(str) ? hl.w2(null, R.raw.dartloop) : null;
        }
        getPaint().setFlags(2);
        if (TextUtils.isEmpty(w2)) {
            return;
        }
        this.n0 = RLottieNative.b(w2, this.e, null, null);
    }

    @Override // p59
    public void d() {
        byte b = this.K;
        if (b != 1) {
            if (b == 2) {
                int i = this.b0 + 1;
                if (i < this.b1) {
                    this.b0 = i;
                    return;
                } else {
                    this.O = true;
                    this.N++;
                    return;
                }
            }
            return;
        }
        int i2 = this.b0 + 1;
        int i3 = this.a1;
        if (i3 == -1) {
            i3 = this.e[0];
        }
        if (i2 < i3) {
            this.b0 = i2;
            return;
        }
        this.b0 = 0;
        this.O = false;
        if (this.V0 != null) {
            this.K = (byte) 2;
        }
        if (this.E) {
            this.y = null;
            this.E = false;
        }
    }

    @Override // p59
    public int e() {
        if (this.m0) {
            return 3;
        }
        return (this.n0 == null || (this.K == 2 && this.V0 == null)) ? 2 : 1;
    }

    @Override // p59
    public void k() {
        if (this.W) {
            i();
            if (this.Q == null && this.n0 != null) {
                y(true);
            }
        }
        if (this.n0 == null && this.V0 == null && this.C0 == null) {
            z();
            return;
        }
        this.U = true;
        if (!q()) {
            stop();
        }
        if (this.l0) {
            D();
        }
    }

    @Override // p59
    public final boolean r() {
        return this.Z0;
    }

    @Override // p59
    public final boolean u() {
        return false;
    }

    @Override // p59
    public int w(Bitmap bitmap, boolean z) {
        RLottieNative rLottieNative;
        byte b = this.K;
        if (b == 1) {
            rLottieNative = this.n0;
        } else if (b == 2) {
            rLottieNative = this.V0;
            if (this.Y0) {
                this.b0 = this.b1 - 1;
            }
        } else {
            rLottieNative = this.n0;
        }
        return rLottieNative.c(this.b0, bitmap, z) < 0 ? 2 : 1;
    }

    @Override // p59
    public void x(boolean z) {
        this.l0 = false;
        this.m0 = true;
        i();
        g();
        if (this.Z0 || this.W0) {
            this.X0 = true;
            return;
        }
        if (this.Q != null || this.y0) {
            this.W = true;
            return;
        }
        y(z);
        ek0 ek0Var = this.C0;
        if (ek0Var != null) {
            RandomAccessFile randomAccessFile = ek0Var.s;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                ek0Var.s = null;
            }
            ek0Var.r = true;
            this.C0 = null;
        }
        z();
    }

    @Override // p59
    public final void y(boolean z) {
        RLottieNative rLottieNative = this.n0;
        RLottieNative rLottieNative2 = this.V0;
        this.n0 = null;
        this.V0 = null;
        if (rLottieNative == null && rLottieNative2 == null) {
            return;
        }
        c39 c39Var = new c39(rLottieNative, rLottieNative2, (byte) 10);
        if (z) {
            ip3.a(c39Var);
        } else {
            Utilities.e.c(c39Var);
        }
    }
}
